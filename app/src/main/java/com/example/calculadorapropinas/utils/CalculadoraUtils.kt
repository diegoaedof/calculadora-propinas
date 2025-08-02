package com.example.calculadorapropinas.utils

class CalculadoraUtils {
    fun calcularPropina(montoTotal: Double, porcentajePropina: Int): Double {
        return montoTotal * porcentajePropina / 100
    }

    fun calcularTotalConPropina(montoTotal: Double, montoPropina: Double): Double {
        return montoTotal + montoPropina
    }
}