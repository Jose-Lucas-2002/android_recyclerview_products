package com.example.catalogoproductos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerProductos = findViewById<RecyclerView>(R.id.recyclerProductos)

        val productos = listOf(
            Producto(
                "Laptop Lenovo IdeaPad",
                R.drawable.ic_laptop,
                "Computadoras",
                "Equipo portátil para estudio, programación y tareas académicas.",
                650.00F
            ),
            Producto(
                "Mouse inalámbrico",
                R.drawable.ic_mouse,
                "Accesorios",
                "Dispositivo cómodo para navegación y trabajo diario.",
                18.50F
            ),
            Producto(
                "Teclado mecánico",
                R.drawable.ic_keyboard,
                "Accesorios",
                "Teclado resistente para escritura rápida y desarrollo de software.",
                45.99F
            ),
            Producto(
                "Audífonos Bluetooth",
                R.drawable.ic_headphones,
                "Audio",
                "Audífonos inalámbricos para clases virtuales y reuniones.",
                32.75F
            ),
            Producto(
                "Monitor 24 pulgadas",
                R.drawable.ic_monitor,
                "Pantallas",
                "Pantalla auxiliar para mejorar la productividad.",
                155.00F
            ),
            Producto(
                "Memoria USB 64GB",
                R.drawable.ic_usb,
                "Almacenamiento",
                "Unidad portátil para guardar documentos y proyectos.",
                12.00F
            ),
            Producto(
                "Disco SSD 1TB",
                R.drawable.ic_ssd,
                "Almacenamiento",
                "Disco de estado sólido para mejorar velocidad y capacidad.",
                89.99F
            )
        )

        recyclerProductos.layoutManager = LinearLayoutManager(this)
        recyclerProductos.adapter = ProductoAdapter(productos)
    }
}
