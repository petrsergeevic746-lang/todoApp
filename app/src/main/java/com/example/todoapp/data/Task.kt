package com.example.todoapp.data

data class Task(
    val id: Int,
    val title: String,
    val description: String = "",
    val category: String = "Общее",
    val isCompleted: Boolean = false
)