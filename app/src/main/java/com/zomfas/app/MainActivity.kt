package com.zomfas.app

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import org.json.JSONArray
import org.json.JSONObject

/**
 * Модель одного урока: название предмета + ссылка на Zoom.
 */
data class Lesson(val subject: String, val link: String)

/**
 * Хранилище уроков в SharedPreferences (JSON-массив).
 * Сервер не нужен - всё сохраняется прямо на телефоне.
 */
object LessonStorage {

    private const val PREFS_NAME = "zomfas_prefs"
    private const val KEY_LESSONS = "lessons_json"

    fun getLessons(context: Context): MutableList<Lesson> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_LESSONS, null) ?: return mutableListOf()
        val result = mutableListOf<Lesson>()
        val array = JSONArray(json)
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            result.add(Lesson(obj.getString("subject"), obj.getString("link")))
        }
        return result
    }

    fun saveLessons(context: Context, lessons: List<Lesson>) {
        val array = JSONArray()
        for (lesson in lessons) {
            val obj = JSONObject()
            obj.put("subject", lesson.subject)
            obj.put("link", lesson.link)
            array.put(obj)
        }
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LESSONS, array.toString())
            .apply()
    }
}

/**
 * Единственный экран приложения. Весь интерфейс строится здесь кодом,
 * отдельных файлов-макетов (layout) не требуется - так меньше файлов в проекте.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var lessons: MutableList<Lesson>
    private lateinit var listContainer: LinearLayout
    private lateinit var emptyText: TextView

    private val bgColor = Color.parseColor("#0F1830")
    private val cardColor = Color.parseColor("#17223F")
    private val iconBgColor = Color.parseColor("#1E2F57")
    private val accentColor = Color.parseColor("#2F6FED")
    private val secondaryText = Color.parseColor("#9FB0D0")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lessons = LessonStorage.getLessons(this)

        val root = FrameLayout(this)
        root.setBackgroundColor(bgColor)

        val title = TextView(this)
        title.text = getString(R.string.app_name)
        title.setTextColor(Color.WHITE)
        title.textSize = 26f
        title.setTypeface(title.typeface, Typeface.BOLD)
        val titleLp = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        titleLp.topMargin = dp(48)
        titleLp.leftMargin = dp(20)
        title.layoutParams = titleLp
        root.addView(title)

        listContainer = LinearLayout(this)
        listContainer.orientation = LinearLayout.VERTICAL

        val scroll = ScrollView(this)
        val scrollLp = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        scrollLp.topMargin = dp(100)
        scroll.layoutParams = scrollLp
        scroll.setPadding(dp(16), dp(8), dp(16), dp(100))
        scroll.clipToPadding = false
        scroll.addView(
            listContainer,
            ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        )
        root.addView(scroll)

        emptyText = TextView(this)
        emptyText.text = getString(R.string.empty_list)
        emptyText.setTextColor(secondaryText)
        emptyText.textSize = 16f
        emptyText.gravity = Gravity.CENTER
        val emptyLp = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            Gravity.CENTER
        )
        emptyText.layoutParams = emptyLp
        root.addView(emptyText)

        val addButton = TextView(this)
        addButton.text = "+"
        addButton.textSize = 28f
        addButton.setTextColor(Color.WHITE)
        addButton.gravity = Gravity.CENTER
        val addBg = GradientDrawable()
        addBg.shape = GradientDrawable.OVAL
        addBg.setColor(accentColor)
        addButton.background = addBg
        val addSize = dp(56)
        val addLp = FrameLayout.LayoutParams(addSize, addSize, Gravity.BOTTOM or Gravity.END)
        addLp.setMargins(0, 0, dp(24), dp(24))
        addButton.layoutParams = addLp
        addButton.isClickable = true
        addButton.elevation = dp(6).toFloat()
        addButton.setOnClickListener { showAddLessonDialog() }
        root.addView(addButton)

        setContentView(root)

        renderList()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun renderList() {
        listContainer.removeAllViews()
        emptyText.visibility = if (lessons.isEmpty()) View.VISIBLE else View.GONE

        for (index in lessons.indices) {
            val lesson = lessons[index]

            val row = LinearLayout(this)
            row.orientation = LinearLayout.HORIZONTAL
            row.gravity = Gravity.CENTER_VERTICAL
            row.setPadding(dp(16), dp(16), dp(16), dp(16))
            val rowBg = GradientDrawable()
            rowBg.setColor(cardColor)
            rowBg.cornerRadius = dp(16).toFloat()
            row.background = rowBg
            val rowLp = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            rowLp.bottomMargin = dp(12)
            row.layoutParams = rowLp

            val icon = TextView(this)
            icon.text = "🎥"
            icon.textSize = 20f
            icon.gravity = Gravity.CENTER
            val iconBg = GradientDrawable()
            iconBg.shape = GradientDrawable.OVAL
            iconBg.setColor(iconBgColor)
            icon.background = iconBg
            val iconSize = dp(44)
            icon.layoutParams = LinearLayout.LayoutParams(iconSize, iconSize)
            row.addView(icon)

            val textCol = LinearLayout(this)
            textCol.orientation = LinearLayout.VERTICAL
            val textColLp = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            textColLp.marginStart = dp(14)
            textCol.layoutParams = textColLp

            val subjectView = TextView(this)
            subjectView.text = lesson.subject
            subjectView.setTextColor(Color.WHITE)
            subjectView.textSize = 17f
            subjectView.setTypeface(subjectView.typeface, Typeface.BOLD)
            subjectView.maxLines = 1
            textCol.addView(subjectView)

            val linkView = TextView(this)
            linkView.text = lesson.link
            linkView.setTextColor(secondaryText)
            linkView.textSize = 13f
            linkView.maxLines = 1
            val linkLp = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            linkLp.topMargin = dp(2)
            linkView.layoutParams = linkLp
            textCol.addView(linkView)

            row.addView(textCol)

            row.setOnClickListener { openZoomLink(lesson.link) }
            row.setOnLongClickListener {
                confirmDelete(lesson, index)
                true
            }

            listContainer.addView(row)
        }
    }

    private fun openZoomLink(link: String) {
        try {
            var url = link.trim()
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://$url"
            }
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.cannot_open_link, Toast.LENGTH_SHORT).show()
        }
    }

    private fun showAddLessonDialog() {
        val container = LinearLayout(this)
        container.orientation = LinearLayout.VERTICAL
        val padH = dp(24)
        container.setPadding(padH, dp(16), padH, dp(8))

        val subjectLayout = TextInputLayout(this)
        subjectLayout.boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
        subjectLayout.hint = getString(R.string.hint_subject)
        val subjectInput = TextInputEditText(this)
        subjectLayout.addView(subjectInput)
        container.addView(subjectLayout)

        val linkLayout = TextInputLayout(this)
        linkLayout.boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_OUTLINE
        linkLayout.hint = getString(R.string.hint_link)
        val linkLp = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        linkLp.topMargin = dp(12)
        linkLayout.layoutParams = linkLp
        val linkInput = TextInputEditText(this)
        linkLayout.addView(linkInput)
        container.addView(linkLayout)

        AlertDialog.Builder(this)
            .setTitle(R.string.add_lesson_title)
            .setView(container)
            .setPositiveButton(R.string.btn_add) { _, _ ->
                val subject = subjectInput.text?.toString()?.trim().orEmpty()
                val link = linkInput.text?.toString()?.trim().orEmpty()
                if (subject.isEmpty() || link.isEmpty()) {
                    Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                lessons.add(Lesson(subject, link))
                LessonStorage.saveLessons(this, lessons)
                renderList()
            }
            .setNegativeButton(R.string.btn_cancel, null)
            .show()
    }

    private fun confirmDelete(lesson: Lesson, index: Int) {
        AlertDialog.Builder(this)
            .setTitle(R.string.delete_confirm_title)
            .setMessage(getString(R.string.delete_confirm_message, lesson.subject))
            .setPositiveButton(R.string.btn_delete) { _, _ ->
                if (index >= 0 && index < lessons.size) {
                    lessons.removeAt(index)
                    LessonStorage.saveLessons(this, lessons)
                    renderList()
                }
            }
            .setNegativeButton(R.string.btn_cancel, null)
            .show()
    }
}
