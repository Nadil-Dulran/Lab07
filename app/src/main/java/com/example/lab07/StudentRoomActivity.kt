package com.example.lab07

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.launch

class StudentRoomActivity : AppCompatActivity() {

    private lateinit var database: AppDatabase
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_room)

        val input = findViewById<EditText>(R.id.nameInput)
        val addBtn = findViewById<Button>(R.id.addBtn)
        val recycler = findViewById<RecyclerView>(R.id.recyclerView)

        adapter = StudentAdapter()
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "lab07_db"
        ).build()

        addBtn.setOnClickListener {
            val name = input.text.toString()

            if (name.isNotEmpty()) {
                lifecycleScope.launch {
                    database.studentDao().insertStudent(Student(name = name))
                }
                input.text.clear()
            }
        }

        lifecycleScope.launch {
            database.studentDao().getAllStudents().collect {
                adapter.submitList(it)
            }
        }
    }
}