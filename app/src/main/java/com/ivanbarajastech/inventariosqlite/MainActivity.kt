package com.ivanbarajastech.inventariosqlite

import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View // Importación correcta para VISIBLE/GONE
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.GravityCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.navigation.NavigationView
import com.ivanbarajastech.inventariosqlite.data.Producto
import com.ivanbarajastech.inventariosqlite.databinding.ActivityMainBinding
import com.ivanbarajastech.inventariosqlite.ui.ProductoAdapter
import com.ivanbarajastech.inventariosqlite.viewmodel.ProductoViewModel
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductoViewModel by viewModels()
    private lateinit var adapter: ProductoAdapter
    private var productosActuales: List<Producto> = emptyList()
    private lateinit var toggle: ActionBarDrawerToggle
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Configurar Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Mi Inventario"

        // 2. Configurar Drawer Toggle (Hambuguesa)
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.abrir_drawer,
            R.string.cerrar_drawer
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 3. Configurar Listeners de Navegación
        binding.navView.setNavigationItemSelectedListener(this)
        // 4. NUEVO: Configurar Listeners de Barra Inferior
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_bottom_home -> {
                    // Ya estamos en la MainActivity (Stock)
                    supportActionBar?.title = "Mi Inventario"
                    true
                }
                R.id.nav_bottom_stats -> {
                    Toast.makeText(this, "Reportes: Próximamente", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_bottom_perfil -> {
                    Toast.makeText(this, "Perfil: Próximamente", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        // 5. Configurar UI y Datos
        configurarRecycler()
        configurarBusqueda()
        configurarEventos()
        observarDatos()
    }

    private fun configurarRecycler() {
        adapter = ProductoAdapter(
            onEditar = { producto -> mostrarDialogoProducto(producto) },
            onEliminar = { producto -> confirmarEliminacion(producto) }
        )
        binding.recyclerProductos.layoutManager = LinearLayoutManager(this)
        binding.recyclerProductos.adapter = adapter
    }

    private fun configurarBusqueda() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filtrar(query.orEmpty())
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                filtrar(newText.orEmpty())
                return true
            }
        })
    }

    private fun configurarEventos() {
        binding.fabAgregar.setOnClickListener {
            mostrarDialogoProducto()
        }
    }

    private fun observarDatos() {
        viewModel.productos.observe(this) { lista ->
            productosActuales = lista
            filtrar(binding.searchView.query?.toString().orEmpty())
            actualizarResumen(lista)
        }
    }

    private fun actualizarResumen(lista: List<Producto>) {
        binding.txtCantidadProductos.text = lista.size.toString()
        // Nota: Asegúrate que tu clase Producto tenga: val total get() = cantidad * precio
        val valorTotal = lista.sumOf { it.cantidad * it.precio }
        binding.txtValorInventario.text = formatoMoneda.format(valorTotal)
    }

    private fun filtrar(texto: String) {
        val resultado = if (texto.isBlank()) {
            productosActuales
        } else {
            productosActuales.filter { it.nombre.contains(texto, ignoreCase = true) }
        }
        adapter.submitList(resultado)
        binding.txtVacio.visibility = if (resultado.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun confirmarEliminacion(producto: Producto) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Eliminar producto")
            .setMessage("¿Deseas eliminar ${producto.nombre} del inventario?")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Eliminar") { _, _ ->
                viewModel.eliminar(producto)
                Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    private fun mostrarDialogoProducto(producto: Producto? = null) {
        val vista = LayoutInflater.from(this).inflate(R.layout.dialog_producto, null)
        val edtNombre = vista.findViewById<EditText>(R.id.edtNombre)
        val edtCantidad = vista.findViewById<EditText>(R.id.edtCantidad)
        val edtPrecio = vista.findViewById<EditText>(R.id.edtPrecio)

        producto?.let {
            edtNombre.setText(it.nombre)
            edtCantidad.setText(it.cantidad.toString())
            edtPrecio.setText(it.precio.toString())
        }

        val dialog = MaterialAlertDialogBuilder(this)
            .setTitle(if (producto == null) "Nuevo producto" else "Editar producto")
            .setView(vista)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Guardar", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val nombre = edtNombre.text.toString().trim()
                val cantidad = edtCantidad.text.toString().trim().toIntOrNull()
                val precio = edtPrecio.text.toString().trim().replace(',', '.').toDoubleOrNull()

                when {
                    nombre.isEmpty() -> edtNombre.error = "Ingresa un nombre"
                    cantidad == null || cantidad < 0 -> edtCantidad.error = "Cantidad inválida"
                    precio == null || precio < 0 -> edtPrecio.error = "Precio inválido"
                    else -> {
                        if (producto == null) {
                            viewModel.insertar(Producto(nombre = nombre, cantidad = cantidad, precio = precio))
                            Toast.makeText(this, "Producto agregado", Toast.LENGTH_SHORT).show()
                        } else {
                            viewModel.actualizar(producto.copy(nombre = nombre, cantidad = cantidad, precio = precio))
                            Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show()
                        }
                        dialog.dismiss()
                    }
                }
            }
        }
        dialog.show()
    }

    // Implementación del menú lateral
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_inicio -> Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
            R.id.nav_categorias -> Toast.makeText(this, "Categorías próximamente", Toast.LENGTH_SHORT).show()
            R.id.nav_ajustes -> Toast.makeText(this, "Ajustes próximamente", Toast.LENGTH_SHORT).show()
        }
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    // Control del botón atrás para el Drawer
    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}