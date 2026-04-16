package com.example.lab07

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnPrefs).setOnClickListener {
            startActivity(Intent(this, SharedPrefsActivity::class.java))
        }

        findViewById<Button>(R.id.btnStorage).setOnClickListener {
            startActivity(Intent(this, StorageActivity::class.java))
        }

        findViewById<Button>(R.id.btnRoom).setOnClickListener {
            startActivity(Intent(this, StudentRoomActivity::class.java))
        }

        findViewById<Button>(R.id.btnSensor).setOnClickListener {
            startActivity(Intent(this, SensorActivity::class.java))
        }

        findViewById<Button>(R.id.btnMedia).setOnClickListener {
            startActivity(Intent(this, MediaActivity::class.java))
        }
    }
}