package com.example.performanceoptimizationexample

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ItemAdapter
    private var itemCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeRecyclerView()
        setupButtons()

        // Загружаем начальные данные
        loadInitialData()
    }

    private fun initializeRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView)

        // ВАЖНАЯ ОПТИМИЗАЦИЯ: фиксированный размер
        recyclerView.setHasFixedSize(true)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ItemAdapter()
        recyclerView.adapter = adapter
    }

    private fun setupButtons() {
        findViewById<Button>(R.id.btnAddItems).setOnClickListener {
            addMoreItems()
        }

        findViewById<Button>(R.id.btnUpdateItems).setOnClickListener {
            updateRandomItems()
        }

        findViewById<Button>(R.id.btnShuffle).setOnClickListener {
            shuffleItems()
        }
    }

    private fun loadInitialData() {
        val initialItems = generateItems(0, 100)
        adapter.submitList(initialItems)
        itemCounter = 100
    }

    private fun generateItems(startId: Int, count: Int): List<Item> {
        return List(count) { index ->
            Item(
                id = startId + index,
                title = "Item #${startId + index}",
                description = "This is description for item ${startId + index}"
            )
        }
    }

    private fun addMoreItems() {
        val currentList = adapter.currentList.toMutableList()
        val newItems = generateItems(itemCounter, 100)
        currentList.addAll(newItems)
        adapter.submitList(currentList)
        itemCounter += 100

        // Прокручиваем к новым элементам
        recyclerView.smoothScrollToPosition(currentList.size - 1)
    }

    private fun updateRandomItems() {
        val currentList = adapter.currentList.toMutableList()
        if (currentList.isNotEmpty()) {
            // Обновляем 5 случайных элементов
            repeat(5) {
                val randomIndex = (0 until currentList.size).random()
                val oldItem = currentList[randomIndex]
                val updatedItem = oldItem.copy(
                    title = "UPDATED Item #${oldItem.id}",
                    description = "This item was updated at ${System.currentTimeMillis() % 10000}"
                )
                currentList[randomIndex] = updatedItem
            }
            adapter.submitList(currentList)
        }
    }

    private fun shuffleItems() {
        val currentList = adapter.currentList.toMutableList()
        currentList.shuffle()
        adapter.submitList(currentList)
    }
}