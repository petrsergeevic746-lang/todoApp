package com.example.todoapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.todoapp.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TaskViewModel : ViewModel() {

    // Используем StateFlow для реактивного хранения списка
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    private var currentId = 0

    init {
        addTask("Купить продукты", "Молоко, Хлеб", "Личные")
        addTask("Сделать отчет", "До конца недели", "Важные")
    }

    fun addTask(title: String, description: String, category: String) {
        val newTask = Task(
            id = currentId++,
            title = title,
            description = description,
            category = category
        )
        _tasks.update { currentList ->
            currentList + newTask
        }
    }

    fun toggleTaskCompletion(task: Task) {
        _tasks.update { currentList ->
            currentList.map {
                if (it.id == task.id) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }

    fun deleteTask(task: Task) {
        _tasks.update { currentList ->
            currentList.filter { it.id != task.id }
        }
    }
}