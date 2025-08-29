package com.example.trabajo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trabajo.ui.theme.TrabajoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrabajoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TransactionList(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TransactionList(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        TransactionItem("Compra en tienda", -50.00, "2025-08-29", Color(0xFFFFE0E0))
        Spacer(modifier = Modifier.height(12.dp))
        TransactionItem("Pago recibido", 120.00, "2025-08-28", Color(0xFFDFFFE0))
        Spacer(modifier = Modifier.height(12.dp))
        TransactionItem("Netflix", -35.00, "2025-08-27", Color(0xFFE0E7FF))
        Spacer(modifier = Modifier.height(12.dp))
        TransactionItem("Venta producto", 200.00, "2025-08-26", Color(0xFFD0F0FF))
        Spacer(modifier = Modifier.height(12.dp))
        TransactionItem("Almuerzo", -25.00, "2025-08-25", Color(0xFFFFF0D0))
    }
}

@Composable
fun TransactionItem(title: String, amount: Double, date: String, backgroundColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(12.dp))
            .border(2.dp, Color.Black, shape = RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = date, fontSize = 14.sp, color = Color.DarkGray)
        }
        // Monto alineado a la derecha con color
        val amountColor = if (amount >= 0) Color.Blue else Color.Red
        Text(
            text = if (amount >= 0) "+ S/${amount}" else "- S/${-amount}",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = amountColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TransactionPreview() {
    TrabajoTheme {
        TransactionList()
    }
}
