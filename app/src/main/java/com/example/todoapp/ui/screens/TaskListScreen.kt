package com.example.todoapp.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todoapp.ui.components.AddTaskDialog
import com.example.todoapp.ui.components.TaskItem
import com.example.todoapp.viewmodel.TaskViewModel

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(viewModel: TaskViewModel) {
    // Подписываемся на изменения списка задач во ViewModel
    val tasks by viewModel.tasks.collectAsState()

    // Состояние для отображения диалога
    var showDialog by remember { mutableStateOf(false) }

    // Группируем задачи по категориям
    val groupedTasks = tasks.groupBy { it.category }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Список дел") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Добавить задачу")
            }
        }
    ) { innerPadding ->

        if (tasks.isEmpty()) {
            // Если список пуст, можно показать сообщение, но оставим простым
            Text(
                text = "Нет задач. Добавьте новую!",
                modifier = Modifier.padding(innerPadding).padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.padding(innerPadding)
            ) {
                // Проходимся по карте сгруппированных задач
                groupedTasks.forEach { (category, tasksInGroup) ->

                    // Заголовок категории (stickyHeader обеспечивает "прилипание" заголовка)
                    stickyHeader {
                        Text(
                            text = category,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(8.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }

                    // Список задач в этой категории
                    items(tasksInGroup) { task ->
                        TaskItem(
                            task = task,
                            onToggleCompletion = { viewModel.toggleTaskCompletion(task) },
                            onDelete = { viewModel.deleteTask(task) }
                        )
                    }
                }
            }
        }

        // Логика отображения диалога
        if (showDialog) {
            AddTaskDialog(
                onDismiss = { showDialog = false },
                onConfirm = { title, desc, cat ->
                    viewModel.addTask(title, desc, cat)
                    showDialog = false
                }
            )
        }
    }
}