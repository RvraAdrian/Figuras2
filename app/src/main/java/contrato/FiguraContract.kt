package com.example.myapplication.contrato

interface FiguraContract {

    interface Vista {
        fun mostrarAreaRectangulo(resultado: String)
        fun mostrarPerimetroRectangulo(resultado: String)

        fun mostrarAreaTriangulo(resultado: String)
        fun mostrarPerimetroTriangulo(resultado: String)

        fun mostrarAreaCirculo(resultado: String)
        fun mostrarPerimetroCirculo(resultado: String)

        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularAreaRectangulo(base: Double, altura: Double)
        fun calcularPerimetroRectangulo(base: Double, altura: Double)

        fun calcularAreaTriangulo(base: Double, altura: Double)
        fun calcularPerimetroTriangulo(lado1: Double, lado2: Double, lado3: Double)

        fun calcularAreaCirculo(radio: Double)
        fun calcularPerimetroCirculo(radio: Double)

        fun destruir()
    }
}