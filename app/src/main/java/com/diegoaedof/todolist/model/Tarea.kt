package com.diegoaedof.todolist.model

data class Tarea(
    var titulo: String,
    var completada: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)