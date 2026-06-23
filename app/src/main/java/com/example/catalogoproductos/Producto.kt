package com.example.catalogoproductos

data class Producto(
    val nombre: String,
    val imagenResId: Int,
    val categoria: String,
    val descripcion: String,
    val precio: Float
)
