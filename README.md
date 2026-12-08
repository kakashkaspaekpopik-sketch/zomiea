# Zomfas — минимальная версия (мало файлов)

Всего в проекте **10 файлов**. Весь интерфейс написан кодом, без отдельных XML-макетов — поэтому файлов стало в 3 раза меньше, чем в первой версии.

Этот README устроен так, что собрать репозиторий можно **прямо на сайте github.com**, без GitHub Desktop и без перетаскивания папок: для каждого файла — готовый путь и готовое содержимое, просто копируй и вставляй.

---

## Шаг 0. Подготовь пустой репозиторий

1. Зайди в свой репозиторий на GitHub.
2. Удали из него всё, что там сейчас есть (проще всего — зайти в Settings репозитория, пролистать вниз, нажать **Delete this repository**, затем создать его заново с тем же именем, **пустым**, без README).

## Шаг 1. Создавай файлы по одному через «Create new file»

На главной странице пустого репозитория нажми **Add file → Create new file**.

В поле с именем файла можно писать путь с `/` — GitHub сам создаст нужные папки. Например, если ввести `app/src/main/AndroidManifest.xml`, он создаст папки `app`, `src`, `main` автоматически.

Повтори это для каждого из 8 текстовых файлов ниже: вставляешь путь → вставляешь содержимое в поле ниже → внизу страницы жмёшь зелёную кнопку **Commit changes**. Затем возвращаешься на главную страницу репозитория и создаёшь следующий файл тем же способом.

### Файл 1 — `settings.gradle.kts`
```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Zomfas"
include(":app")
```

### Файл 2 — `build.gradle.kts`
```kotlin
plugins {
    id("com.android.application") version "8.5.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false
}
```

### Файл 3 — `gradle.properties`
```properties
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8
android.useAndroidX=true
kotlin.code.style=official
android.nonTransitiveRClass=true
```

### Файл 4 — `.gitignore`
```gitignore
*.iml
.gradle
/local.properties
/.idea
.DS_Store
/build
app/build
.externalNativeBuild
.cxx
```

### Файл 5 — `app/build.gradle.kts`
```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.zomfas.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.zomfas.app"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
}
```

### Файл 6 — `app/src/main/AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:allowBackup="true"
        android:icon="@drawable/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.Zomfas"
        android:supportsRtl="true">

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

### Файл 7 — `app/src/main/res/values/values.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources xmlns:tools="http://schemas.android.com/tools">

    <!-- Цвета -->
    <color name="zomfas_blue_light">#2F6FED</color>
    <color name="zomfas_blue_dark">#0F2559</color>

    <!-- Тексты -->
    <string name="app_name">Zomfas</string>
    <string name="add_lesson_title">Новый урок</string>
    <string name="hint_subject">Название предмета</string>
    <string name="hint_link">Ссылка на Zoom</string>
    <string name="btn_add">Добавить</string>
    <string name="btn_cancel">Отмена</string>
    <string name="btn_delete">Удалить</string>
    <string name="empty_list">Пока нет уроков.\nНажмите «+», чтобы добавить первый.</string>
    <string name="error_empty_fields">Заполните оба поля</string>
    <string name="delete_confirm_title">Удалить урок?</string>
    <string name="delete_confirm_message">Урок «%1$s» будет удалён</string>
    <string name="cannot_open_link">Не удалось открыть ссылку</string>

    <!-- Тема -->
    <style name="Theme.Zomfas" parent="Theme.MaterialComponents.DayNight.NoActionBar">
        <item name="colorPrimary">@color/zomfas_blue_light</item>
        <item name="colorPrimaryDark">@color/zomfas_blue_dark</item>
        <item name="colorAccent">@color/zomfas_blue_light</item>
        <item name="android:statusBarColor" tools:targetApi="21">@color/zomfas_blue_dark</item>
    </style>

</resources>
```

### Файл 8 — `app/src/main/java/com/zomfas/app/MainActivity.kt`
```kotlin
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

data class Lesson(val subject: String, val link: String)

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
```

### Файл 9 — `.github/workflows/build-apk.yml`
```yaml
name: Build APK

on:
  push:
    branches: [ "main" ]
  workflow_dispatch: {}

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - name: Checkout code
        uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '17'

      - name: Set up Gradle
        uses: gradle/actions/setup-gradle@v4
        with:
          gradle-version: 8.9

      - name: Build debug APK
        run: gradle assembleDebug --no-daemon

      - name: Upload APK
        uses: actions/upload-artifact@v4
        with:
          name: Zomfas-apk
          path: app/build/outputs/apk/debug/app-debug.apk
```

---

## Шаг 2. Загрузи иконку приложения (единственный файл-картинку)

Иконка — это картинка, её нельзя вставить текстом, поэтому для неё отдельный способ:

1. В адресной строке браузера открой:
   `https://github.com/ТВОЙ_ЛОГИН/НАЗВАНИЕ_РЕПОЗИТОРИЯ/upload/main/app/src/main/res/drawable`
   (подставь свой логин и имя репозитория вместо заглавных слов).
2. GitHub откроет страницу загрузки файлов именно в эту папку (она создастся автоматически, даже если её ещё нет).
3. Перетащи туда файл `ic_launcher.png` из присланного архива `ZomfasMini.zip` (или возьми готовую иконку оттуда).
4. Внизу нажми **Commit changes**.

## Шаг 3. Проверь, что всё собралось правильно

Зайди на главную страницу репозитория — должно быть примерно так:
```
📁 .github
📁 app
📄 .gitignore
📄 README.md
📄 build.gradle.kts
📄 gradle.properties
📄 settings.gradle.kts
```
Зайди внутрь `app/src/main/res/drawable` — там должен лежать `ic_launcher.png`.

## Шаг 4. Дождись сборки APK

1. Открой вкладку **Actions** вверху репозитория.
2. Увидишь запущенный workflow «Build APK» — подожди 2-4 минуты, пока появится зелёная галочка.
3. Открой завершённый workflow → внизу раздел **Artifacts** → `Zomfas-apk` → скачай.
4. Внутри архива — файл `app-debug.apk`. Перекинь его на телефон и установи (Android попросит разрешить установку из этого источника — разреши).

Если на каком-то шаге Actions покажет красный крестик (ошибка) — пришли скриншот лога ошибки, разберёмся.

---

## Как пользоваться приложением
- Список уроков на главном экране.
- Нажатие на урок — сразу открывает Zoom по сохранённой ссылке.
- Кнопка «+» внизу справа — добавить урок (название + ссылка).
- Долгое нажатие на урок — удалить его.
- Всё хранится прямо на телефоне, без интернета и серверов.
# zomiea
