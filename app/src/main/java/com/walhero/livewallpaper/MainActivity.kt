package com.walhero.livewallpaper

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.app_name)
        setContentView(buildContent())
        updateStatus()
    }

    private fun buildContent(): ScrollView {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(22), dp(36), dp(22), dp(36))
            setBackgroundColor(Color.rgb(248, 250, 252))
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        val title = TextView(this).apply {
            text = "Walhero Live Wallpaper"
            textSize = 26f
            setTextColor(Color.rgb(15, 23, 42))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp(10))

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : Activity() {
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.app_name)
        MobileAds.initialize(this) {}
        setContentView(buildScreen())
        updateStatus()
    }

    private fun buildScreen(): LinearLayout {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(248, 250, 252))
        }

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize

import android.app.Activity
import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : Activity() {
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = getString(R.string.app_name)
        MobileAds.initialize(this) {}
        setContentView(buildScreen())
        updateStatus()
    }

    private fun buildScreen(): LinearLayout {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(248, 250, 252))
        }
        container.addView(
            buildContent(),
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f)
        )
        val adView = AdView(this).apply {
            setAdSize(AdSize.BANNER)
            adUnitId = AD_UNIT_ID
        }
        container.addView(
            adView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { gravity = Gravity.CENTER_HORIZONTAL }
        )
        adView.loadAd(AdRequest.Builder().build())
        return container
    }

    private fun buildContent(): ScrollView {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(22), dp(36), dp(22), dp(36))
            setBackgroundColor(Color.rgb(248, 250, 252))
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        val title = TextView(this).apply {
            text = "Walhero Live Wallpaper"
            textSize = 26f
            setTextColor(Color.rgb(15, 23, 42))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp(10))
        }

        val subtitle = TextView(this).apply {
            text = "\u0627\u062e\u062a\u0627\u0631 \u0641\u064a\u062f\u064a\u0648 \u0645\u0646 \u0627\u0644\u0647\u0627\u062a\u0641 \u0648\u062e\u0644\u0651\u064a\u0647 \u062e\u0644\u0641\u064a\u0629 \u0645\u062a\u062d\u0631\u0643\u0629."
            textSize = 16f
            setTextColor(Color.rgb(71, 85, 105))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp(22))
        }

        statusText = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.rgb(30, 41, 59))
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }

        val chooseButton = Button(this).apply {
            text = "\u0627\u062e\u062a\u064a\u0627\u0631 \u0641\u064a\u062f\u064a\u0648"
            setOnClickListener { openVideoPicker() }
        }

        val setButton = Button(this).apply {
            text = "\u062a\u0639\u064a\u064a\u0646 \u0643\u062e\u0644\u0641\u064a\u0629 \u0645\u062a\u062d\u0631\u0643\u0629"
            setOnClickListener { openWallpaperSetter() }
        }

        val batteryButton = Button(this).apply {
            text = "\u0625\u0639\u062f\u0627\u062f\u0627\u062a \u0627\u0644\u0628\u0637\u0627\u0631\u064a\u0629 \u0641\u064a OPPO"
            setOnClickListener { openBatterySettings() }
        }

        val note = TextView(this).apply {
            text = "\u0645\u0644\u0627\u062d\u0638\u0629: \u0641\u064a \u0628\u0639\u0636 \u0647\u0648\u0627\u062a\u0641 OPPO \u064a\u0644\u0632\u0645 \u0627\u0644\u0633\u0645\u0627\u062d \u0644\u0644\u062a\u0637\u0628\u064a\u0642 \u0628\u0627\u0644\u0639\u0645\u0644 \u0641\u064a \u0627\u0644\u062e\u0644\u0641\u064a\u0629 \u062d\u062a\u0649 \u0644\u0627 \u062a\u062a\u0648\u0642\u0641 \u0627\u0644\u062e\u0644\u0641\u064a\u0629."
            textSize = 14f
            setTextColor(Color.rgb(100, 116, 139))
            gravity = Gravity.CENTER
            setPadding(0, dp(16), 0, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(statusText, matchWrap())
        root.addView(chooseButton, buttonParams())
        root.addView(setButton, buttonParams())
        root.addView(batteryButton, buttonParams())
        root.addView(note, matchWrap())

        return ScrollView(this).apply { addView(root) }
    }

    private fun openVideoPicker() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "video/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        startActivityForResult(intent, REQUEST_VIDEO)
    }

    @Deprecated("Deprecated in platform API, kept intentionally to avoid external dependencies.")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_VIDEO && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            val takeFlags = data.flags and Intent.FLAG_GRANT_READ_URI_PERMISSION
            try {
                contentResolver.takePersistableUriPermission(uri, takeFlags)
            } catch (_: SecurityException) {
                // Some file managers may not grant persistent permission.
            }
            prefs().edit().putString(KEY_VIDEO_URI, uri.toString()).apply()
            updateStatus()
            Toast.makeText(this, "\u062a\u0645 \u0627\u062e\u062a\u064a\u0627\u0631 \u0627\u0644\u0641\u064a\u062f\u064a\u0648", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openWallpaperSetter() {
        if (getSavedVideoUri(this).isNullOrBlank()) {
            Toast.makeText(this, "\u0627\u062e\u062a\u0627\u0631 \u0641\u064a\u062f\u064a\u0648 \u0642\u0628\u0644 \u062a\u0639\u064a\u064a\u0646 \u0627\u0644\u062e\u0644\u0641\u064a\u0629", Toast.LENGTH_LONG).show()
            return
        }
        val component = ComponentName(this, VideoLiveWallpaperService::class.java)
        val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
            putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT, component)
        }
        try {
            startActivity(intent)
        } catch (_: Exception) {
            startActivity(Intent(WallpaperManager.ACTION_LIVE_WALLPAPER_CHOOSER))
        }
    }

    private fun openBatterySettings() {
        try {
            startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
        } catch (_: Exception) {
            startActivity(Intent(Settings.ACTION_SETTINGS))
        }
    }

    private fun updateStatus() {
        val selected = getSavedVideoUri(this)
        statusText.text = if (selected.isNullOrBlank()) {
            "\u0644\u0645 \u064a\u062a\u0645 \u0627\u062e\u062a\u064a\u0627\u0631 \u0641\u064a\u062f\u064a\u0648 \u0628\u0639\u062f."
        } else {
            "\u0627\u0644\u0641\u064a\u062f\u064a\u0648 \u0645\u062d\u0641\u0648\u0638 \u0648\u062c\u0627\u0647\u0632 \u0644\u0644\u062a\u0639\u064a\u064a\u0646."
        }
    }

    private fun prefs() = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun matchWrap(): LinearLayout.LayoutParams = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { bottomMargin = dp(14) }

    private fun buttonParams(): LinearLayout.LayoutParams = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { topMargin = dp(10) }

    companion object {
        private const val REQUEST_VIDEO = 2101
        private const val AD_UNIT_ID = "ca-app-pub-2807969310197931/5118251844"
        const val PREFS_NAME = "walhero_live_wallpaper_prefs"
        const val KEY_VIDEO_URI = "video_uri"

        fun getSavedVideoUri(context: Context): String? {
            return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_VIDEO_URI, null)
        }
    }
}
