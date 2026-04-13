package com.example.tugasaplikasiandro1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SupplierListActivity : AppCompatActivity() {

    private val supplierList = listOf(
        Supplier(1, "PT. Elektronik Maju", "0812-3456-7890", "Jl. Industri No. 12, Jakarta"),
        Supplier(2, "CV. Aksesoris Kita", "0857-1122-3344", "Jl. Mangga Dua No. 5, Jakarta"),
        Supplier(3, "Global Tech Supply", "021-5556677", "Kawasan Bitung, Tangerang"),
        Supplier(4, "Surya Komputer", "0813-9988-7766", "Jl. Ahmad Yani No. 45, Bandung"),
        Supplier(5, "Logistik Prima", "0819-0011-2233", "Pelabuhan Tanjung Priok, Jakarta")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supplier_list)

        val rvSuppliers = findViewById<RecyclerView>(R.id.rvSuppliers)
        rvSuppliers.layoutManager = LinearLayoutManager(this)
        rvSuppliers.adapter = SupplierAdapter(supplierList)
    }
}
