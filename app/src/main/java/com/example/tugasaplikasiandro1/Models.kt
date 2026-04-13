package com.example.tugasaplikasiandro1

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val stock: Int,
    val price: String
)

data class Supplier(
    val id: Int,
    val name: String,
    val contact: String,
    val address: String
)
