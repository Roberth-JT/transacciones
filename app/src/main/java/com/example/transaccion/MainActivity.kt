package com.example.transaccion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.transaccion.entitles.Transaccion

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val transacciones = listOf(
                Transaccion("Compra en tienda ", "28/08/25 07:30", 150.75, true),
                Transaccion("Pago de Servicios", "27/08/25 10:00", 80.5, true),
                Transaccion("Venta de Artículo", "26/08/25 15:45", 200.0, false),
                Transaccion("vuelto de la tienda", "28/08/25 10:00", 20.5, false),
                Transaccion("Pago de salchipollo", "29/08/25 19:00", 10.0, true),
                Transaccion(" cobro de arriendo", "30/08/25 12:00", 600.5, false),
                Transaccion("Pago de netflix", "30/08/25 10:00", 79.9, true),
                Transaccion("Recarga yape", "30/08/25 9:00", 500.5, false),




                )
            Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                ListaTransacciones(transacciones)
            }
        }
    }
}

@Composable
fun ListaTransacciones(transacciones: List<Transaccion>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(transacciones) { transaccion ->
            TransaccionItem(transaccion)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun TransaccionItem(transaccion: Transaccion) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFEFEFEF), shape = RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Text(
                text = transaccion.titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = transaccion.fecha,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
        Text(
            text = "S/${transaccion.monto}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = if (transaccion.esGasto) Color.Red else Color.Blue,
            modifier = Modifier.align(Alignment.CenterEnd)
        )
    }
}
