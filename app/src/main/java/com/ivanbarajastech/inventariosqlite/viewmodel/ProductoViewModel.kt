package com.ivanbarajastech.inventariosqlite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.ivanbarajastech.inventariosqlite.data.AppDatabase
import com.ivanbarajastech.inventariosqlite.data.Producto
import com.ivanbarajastech.inventariosqlite.repository.ProductoRepository
import kotlinx.coroutines.launch

class ProductoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductoRepository
    val productos: LiveData<List<Producto>>

    init {
        val dao = AppDatabase.getDatabase(application).productoDao()
        repository = ProductoRepository(dao)
        productos = repository.todosLosProductos
    }

    fun insertar(producto: Producto) = viewModelScope.launch {
        repository.insertar(producto)
    }

    fun actualizar(producto: Producto) = viewModelScope.launch {
        repository.actualizar(producto)
    }

    fun eliminar(producto: Producto) = viewModelScope.launch {
        repository.eliminar(producto)
    }
}
