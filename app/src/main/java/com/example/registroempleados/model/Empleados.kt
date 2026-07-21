package com.example.registroempleados.model

data class Empleado(
    val id: Long =System.currentTimeMillis(),
    val nombreCompleto: String,
    val cargo: String,
    val departamento: String,
    val salario: String,
    val fechaContratacion: String
)
