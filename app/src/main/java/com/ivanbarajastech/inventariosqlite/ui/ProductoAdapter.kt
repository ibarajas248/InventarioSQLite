package com.ivanbarajastech.inventariosqlite.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ivanbarajastech.inventariosqlite.data.Producto
import com.ivanbarajastech.inventariosqlite.databinding.ItemProductoBinding
import java.text.NumberFormat
import java.util.Locale

class ProductoAdapter(
    private val onEditar: (Producto) -> Unit,
    private val onEliminar: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    private val lista = mutableListOf<Producto>()
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    inner class ProductoViewHolder(private val binding: ItemProductoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(producto: Producto) {
            binding.txtNombre.text = producto.nombre
            binding.txtCantidad.text = "Cantidad: ${producto.cantidad}"
            binding.txtPrecio.text = "Precio unitario: ${formatoMoneda.format(producto.precio)}"
            binding.txtTotal.text = "Valor total: ${formatoMoneda.format(producto.total)}"

            binding.btnEditar.setOnClickListener { onEditar(producto) }
            binding.btnEliminar.setOnClickListener { onEliminar(producto) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val binding = ItemProductoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        holder.bind(lista[position])
    }

    override fun getItemCount(): Int = lista.size

    fun submitList(nuevaLista: List<Producto>) {
        lista.clear()
        lista.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}
