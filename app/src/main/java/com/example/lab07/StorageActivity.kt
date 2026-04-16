package com.example.lab07

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class StorageActivity : AppCompatActivity() {

    private val fileName = "notes.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_storage)

        val input = findViewById<EditText>(R.id.inputText)
        val output = findViewById<TextView>(R.id.outputText)

        findViewById<Button>(R.id.saveBtn).setOnClickListener {
            openFileOutput(fileName, MODE_PRIVATE).use {
                it.write(input.text.toString().toByteArray())
            }
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.readBtn).setOnClickListener {
            val text = openFileInput(fileName).bufferedReader().use {
                it.readText()
            }
            output.text = text
        }
    }
}