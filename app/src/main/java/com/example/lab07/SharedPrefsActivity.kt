package com.example.lab07

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity
class SharedPrefsActivity : AppCompatActivity() {

    private lateinit var root: View
    private lateinit var light: RadioButton
    private lateinit var dark: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shared_prefs)

        root = findViewById(R.id.rootLayout)
        light = findViewById(R.id.radioLight)
        dark = findViewById(R.id.radioDark)

        val prefs = getSharedPreferences("ThemePrefs", MODE_PRIVATE)
        val saved = prefs.getString("theme", "light")

        if (saved == "dark") {
            dark.isChecked = true
            root.setBackgroundColor(Color.DKGRAY)
        } else {
            light.isChecked = true
            root.setBackgroundColor(Color.WHITE)
        }

        light.setOnClickListener {
            prefs.edit().putString("theme", "light").apply()
            root.setBackgroundColor(Color.WHITE)
        }

        dark.setOnClickListener {
            prefs.edit().putString("theme", "dark").apply()
            root.setBackgroundColor(Color.DKGRAY)
        }
    }
}