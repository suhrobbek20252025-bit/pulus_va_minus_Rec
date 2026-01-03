package com.example.recview_

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvProducts)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        val products = mutableListOf(
            Product("Apple", 0),
            Product("Banana", 0),
            Product("Orange", 0)
        )

        rv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        rv.adapter = ProductAdapter(products) { updatedList ->
            val total = updatedList.sumOf { it.count }
            txtResult.text = "Total: $total"
        }
    }
}
