package com.example.mycalculator

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class CalculadoraViewModel : ViewModel() {
    private val chefMatematico = CalculadoraModel()

    //Estado de la pantalla principal
    var pantalla by mutableStateOf("0")
        private set

    //Control de visibilidad del historial
    var mostrarHistorial by mutableStateOf(false)
        private set

    private val _historial = mutableStateListOf<String>()
    val historial: List<String> get() = _historial

    private var primerNumero = 0.0
    private var operacionActual = ""
    private var esNuevaOperacion = true

    // Fun para mostrar/ocultar el historial
    fun toggleHistorial() {
        mostrarHistorial = !mostrarHistorial
    }

    fun numeroPulsado(numero: String) {
        if (pantalla == "0" || esNuevaOperacion) {
            pantalla = numero
        } else {
            pantalla += numero
        }
        esNuevaOperacion = false
    }

    fun operacionPulsada(op: String) {
        primerNumero = pantalla.toDoubleOrNull() ?: 0.0
        operacionActual = op
        esNuevaOperacion = true
    }

    fun limpiarPantalla() {
        pantalla = "0"
        primerNumero = 0.0
        operacionActual = ""
        esNuevaOperacion = true
    }

    fun puntoPulsado() {
        if (esNuevaOperacion) {
            pantalla = "0."
            esNuevaOperacion = false
        } else if (!pantalla.contains(".")) {
            pantalla += "."
        }
    }

    fun calcularResultado() {
        val segundoNumero = pantalla.toDoubleOrNull() ?: 0.0
        val resultado = chefMatematico.realizarOperacion(primerNumero, segundoNumero, operacionActual)

        val operacionCompleta = "$primerNumero $operacionActual $segundoNumero = $resultado"
        _historial.add(0, operacionCompleta) // Añade al inicio de la lista

        pantalla = if (resultado % 1 == 0.0) resultado.toInt().toString() else resultado.toString()
        esNuevaOperacion = true
    }
}