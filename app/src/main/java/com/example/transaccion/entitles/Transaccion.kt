package com.example.transaccion.entitles

data class Transaccion (

    val titulo: String,
    val fecha: String,
    val monto: Double,
    val esGasto: Boolean // true = gasto, false = ingreso

     )