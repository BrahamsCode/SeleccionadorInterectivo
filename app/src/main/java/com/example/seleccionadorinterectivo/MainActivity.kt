package com.example.seleccionadorinterectivo

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.spOpciones)
        val btnMostrar = findViewById<Button>(R.id.btnMostrar)
        val imgFruta = findViewById<ImageView>(R.id.imgFruta)
        val txtDescripcion = findViewById<TextView>(R.id.txtDescripcion)

        // Cargar datos desde arrays.xml
        val frutas = resources.getStringArray(R.array.frutas_array)
        val descripciones = resources.getStringArray(R.array.frutas_descripciones)
        val drawableNames = resources.getStringArray(R.array.frutas_drawables)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            frutas
        )
        spinner.adapter = adapter

        // Actualizar UI cuando cambia la selección
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val nombre = frutas[position]
                val descripcion = descripciones.getOrNull(position) ?: ""
                txtDescripcion.text = descripcion

                // Obtener drawable por nombre
                val drawableName = drawableNames.getOrNull(position) ?: "ic_launcher_foreground"
                val resId = resources.getIdentifier(drawableName, "drawable", packageName)
                if (resId != 0) {
                    imgFruta.setImageResource(resId)
                } else {
                    imgFruta.setImageResource(R.drawable.ic_launcher_foreground)
                }

                Toast.makeText(this@MainActivity, nombre, Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                txtDescripcion.text = getString(R.string.desc_placeholder)
            }
        }

        // Botón para mostrar la selección actual (retrocompatibilidad con diseño previo)
        btnMostrar.setOnClickListener {
            val seleccion = spinner.selectedItem.toString()
            Toast.makeText(this, "Seleccionaste: $seleccion", Toast.LENGTH_LONG).show()
        }
    }
}





