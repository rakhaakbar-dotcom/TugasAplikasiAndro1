package com.example.tugasaplikasiandro1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductListActivity : AppCompatActivity() {

    private val productList = listOf(
        Product(1, "Laptop Pro 14", "Elektronik", 15, "Rp 15.000.000"),
        Product(2, "Mouse Wireless", "Aksesoris", 50, "Rp 250.000"),
        Product(3, "Keyboard Mechanical", "Aksesoris", 20, "Rp 850.000"),
        Product(4, "Monitor 4K 27\"", "Elektronik", 10, "Rp 4.500.000"),
        Product(5, "Webcam HD", "Aksesoris", 30, "Rp 600.000"),
        Product(6, "Headset Gaming", "Aksesoris", 25, "Rp 1.200.000"),
        Product(7, "Printer Laser", "Elektronik", 5, "Rp 2.800.000")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val rvProducts = findViewById<RecyclerView>(R.id.rvProducts)
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = ProductAdapter(productList)
    }
}
