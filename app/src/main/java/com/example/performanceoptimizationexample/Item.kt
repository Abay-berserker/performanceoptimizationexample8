package com.example.performanceoptimizationexample

data class Item(
    val id: Int,
    val title: String,
    val description: String = "Description for item #$id"
)