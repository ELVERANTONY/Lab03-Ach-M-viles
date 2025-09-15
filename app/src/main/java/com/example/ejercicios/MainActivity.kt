package com.example.ejercicios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicios.ui.theme.EjerciciosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjerciciosTheme {
                CourseScreen()
            }
        }
    }
}

@Composable
fun CourseScreen() {
    var name by remember { mutableStateOf("") }
    var greeting by remember { mutableStateOf("Hello, Student!") }

    // Usamos Box para centrar todo el contenido
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Título
            Text(
                text = "Welcome to the Course!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Texto de saludo
            Text(
                text = greeting,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Caja de texto
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Enter your name") }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Dos botones en la misma fila
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        greeting = if (name.isNotBlank()) "Accepted, $name!" else "Accepted!"
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1ABC9C), // Turquesa
                        contentColor = Color.White
                    ),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("Accept")
                }

                Button(
                    onClick = {
                        greeting = if (name.isNotBlank()) "Declined, $name!" else "Declined!"
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE74C3C), // Rojo
                        contentColor = Color.White
                    )
                ) {
                    Text("Decline")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Imagen cargada desde drawable
            Image(
                painter = painterResource(id = R.drawable.imagenfondo),
                contentDescription = "Imagen decorativa",
                modifier = Modifier.size(150.dp)
            )
        }
    }
}
