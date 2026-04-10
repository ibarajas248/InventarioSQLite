package com.ivanbarajastech.inventariosqlite.repository

import com.ivanbarajastech.inventariosqlite.data.Producto
import com.ivanbarajastech.inventariosqlite.data.ProductoDao

class ProductoRepository(private val productoDao: ProductoDao) {

    val todosLosProductos = productoDao.obtenerProductos()

    suspend fun insertar(producto: Producto) {
        productoDao.insertar(producto)
    }

    suspend fun actualizar(producto: Producto) {
        productoDao.actualizar(producto)
    }

    suspend fun eliminar(producto: Producto) {
        productoDao.eliminar(producto)
    }
}
