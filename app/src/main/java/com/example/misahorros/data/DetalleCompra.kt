package com.example.misahorros.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "detalle_compra",
    foreignKeys = [
        ForeignKey(
            entity = Compra::class,
            parentColumns = ["id"],
            childColumns = ["idCompra"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DetalleCompra(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val idCompra: Int,
    val nombreProducto: String,   //  agrega este campo
    val precio: Double,
    val cantidad: Int,
    val descuento: Double,        // agrega este campo
    val totalProducto: Double     // agrega este campo
)
