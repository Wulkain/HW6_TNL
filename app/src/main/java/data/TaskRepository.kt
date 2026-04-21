package data

import model.Task


interface TaskRepository {
    suspend fun getAllTasks(): List<Task>
    suspend fun addTask(title: String): Long
    suspend fun deleteTask(id: Int): Int
    suspend fun updateTaskStatus(id: Int, isCompleted: Boolean)
}