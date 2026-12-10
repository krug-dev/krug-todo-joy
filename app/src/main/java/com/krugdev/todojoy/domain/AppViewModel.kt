package com.krugdev.todojoy

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

enum class Priority { LOW, MEDIUM, HIGH, URGENT }

data class Task(val id: Int, val title: String, val priority: Priority, val done: Boolean = false)

class TasksViewModel : ViewModel() {
    private val _tasks = mutableStateListOf(
        Task(1, "Подготовить презентацию", Priority.URGENT),
        Task(2, "Утренняя зарядка", Priority.HIGH),
        Task(3, "Прочитать главу", Priority.MEDIUM),
    )
    val tasks: List<Task> get() = _tasks

    val completed: Int get() = _tasks.count { it.done }
    val streakDays: Int get() = 7

    fun toggle(id: Int) {
        val index = _tasks.indexOfFirst { it.id == id }
        if (index >= 0) _tasks[index] = _tasks[index].copy(done = !_tasks[index].done)
    }
}
