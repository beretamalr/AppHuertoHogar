package com.example.apphuertohogar


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels // Importante
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.huertohogar.data.Producto // Importa tu modelo
import com.example.huertohogar.ui.screens.MainViewModel // Importa tu ViewModel
import com.example.apphuertohogar.ui.theme.HogarHuertoTheme

class MainActivity : ComponentActivity() {


    // Así creas la instancia de tu ViewModel
    private val viewModel: MainViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HogarHuertoTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 1. Observa el estado del ViewModel
                    val uiState by viewModel.uiState.collectAsState()


                    // 2. Llama a tu pantalla principal pasándole el estado
                    PantallaPrincipal(
                        productosMuestra = uiState.productosMuestra,
                        productosSeccion = uiState.productosSeccion
                    )
                }
            }
        }
    }
}


// --- Este es tu Composable (La VISTA) ---
@Composable
fun PantallaPrincipal(
    productosMuestra: List<Producto>,
    productosSeccion: List<Producto>,
    modifier: Modifier = Modifier
) {
    // Usamos LazyColumn para listas que pueden ser largas
    LazyColumn(modifier = modifier.padding(16.dp)) {


        // --- Sección de Muestra ---
        item {
            Text(
                text = "Nuestros Productos Destacados",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(productosMuestra) { producto ->
            ProductoItem(producto = producto) // Un Composable para cada item
        }


        // --- Sección de Todos los Productos ---
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Catálogo Completo",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        items(productosSeccion) { producto ->
            ProductoItem(producto = producto) // Reutilizamos el Composable
        }
    }
}


// Composable reutilizable para mostrar un solo producto
@Composable
fun ProductoItem(producto: Producto, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(vertical = 8.dp)) {
        Text(text = producto.nombre, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
        Text(text = "$${producto.precio}", color = MaterialTheme.colorScheme.primary)
        Text(text = producto.descripcion, fontSize = 14.sp)
    }
}


// --- Preview (Vista previa para Android Studio) ---
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HogarHuertoTheme{
        val muestra = listOf(
            Producto("1", "Manzana", 1200.0, 10, "Manzana roja", "Frutas")
        )
        val todos = listOf(
            Producto("1", "Manzana", 1200.0, 10, "Manzana roja", "Frutas"),
            Producto("2", "Lechuga", 900.0, 20, "Lechuga fresca", "Verduras")
        )
        PantallaPrincipal(productosMuestra = muestra, productosSeccion = todos)
    }
}