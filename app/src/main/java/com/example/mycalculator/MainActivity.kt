package com.example.mycalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels

class MainActivity : ComponentActivity() {

    // El dueño sigue contratando al mismo Camarero (ViewModel)
    private val calculadoraViewModel: CalculadoraViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // El dueño sigue mostrando el mismo Comedor (Vista)
            // y le entrega al Camarero para que atienda.
            CalculadoraView(calculadoraViewModel)
        }
    }
}