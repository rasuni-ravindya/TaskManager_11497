package com.example.taskmanager.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.taskmanager.data.Task
import com.example.taskmanager.data.TaskDatabase
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TaskDatabase.getDatabase(application).taskDao()

    val allTasks: LiveData<List<Task>> = dao.getAllTasks()

    fun addTask(title: String, desc: String) = viewModelScope.launch {
        dao.insert(Task(title = title, description = desc))
    }
}