package com.example.taskmanager

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanager.data.Task
import com.example.taskmanager.data.TaskDatabase
import com.example.taskmanager.ui.TaskAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TaskAdapter
    private lateinit var db: TaskDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // initialize Database
        db = TaskDatabase.getDatabase(this)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        adapter = TaskAdapter(emptyList()) { updatedTask ->
            updateTaskStatus(updatedTask)
        }
        recyclerView.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            showAddTaskDialog()
        }

        loadTasks() // load data
    }

    private fun loadTasks() {
        CoroutineScope(Dispatchers.IO).launch {
            val tasks = db.taskDao().getAllTasksList()
            withContext(Dispatchers.Main) {
                adapter.updateTasks(tasks)
            }
        }
    }

    private fun showAddTaskDialog() {
        val builder = AlertDialog.Builder(this)
        val dialogLayout = layoutInflater.inflate(R.layout.add_dialogue_task, null)
        val editTitle = dialogLayout.findViewById<EditText>(R.id.editTitle)
        val editDescription = dialogLayout.findViewById<EditText>(R.id.editDescription)

        builder.setView(dialogLayout)
            .setPositiveButton("Save") { _, _ ->
                val title = editTitle.text.toString()
                val desc = editDescription.text.toString()

                // secure coding - input validation
                if (title.isNotBlank()) {
                    saveTask(Task(title = title, description = desc))
                } else {
                    Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun saveTask(task: Task) {
        CoroutineScope(Dispatchers.IO).launch {
            db.taskDao().insert(task)
            loadTasks() // Refresh list after saving
        }
    }

    // to keep box checked after restarting
    private fun updateTaskStatus(task: Task) {
        CoroutineScope(Dispatchers.IO).launch {
            db.taskDao().update(task)
        }
    }
}