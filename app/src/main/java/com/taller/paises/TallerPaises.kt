//Manuel Campos 8-1022-1118
//Grupo: 1SF241

package com.taller.paises

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppContent()
            }
        }
    }
}

@Composable
fun AppContent() {
    // Lista de favoritos compartida entre pantallas
    val favoritos = remember { mutableStateListOf<String>() }
    var mostrarFavoritos by remember { mutableStateOf(false) }

    if (mostrarFavoritos) {
        PantallaFavoritos(
            favoritos = favoritos,
            onVolver = { mostrarFavoritos = false }
        )
    } else {
        CountryListScreen(
            favoritos = favoritos,
            onVerFavoritos = { mostrarFavoritos = true }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryListScreen(
    favoritos: MutableList<String>,
    onVerFavoritos: () -> Unit
) {
    val context = LocalContext.current

    // Lista de países - se puede agregar más
    val paises = remember {
        mutableStateListOf(
            "Panamá", "México", "Argentina", "Chile", "Colombia",
            "España", "Italia", "Francia", "Japón", "Brasil",
            "Perú", "Uruguay", "Ecuador", "Bolivia", "Paraguay",
            "Venezuela", "Costa Rica", "Guatemala", "Alemania", "Portugal"
        )
    }

    var nuevoPais by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Países") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    TextButton(onClick = onVerFavoritos) {
                        Text("Favoritos (${favoritos.size})", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {

            // Campo para agregar un nuevo país
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = nuevoPais,
                    onValueChange = { nuevoPais = it },
                    label = { Text("Agregar país") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (nuevoPais.isNotBlank()) {
                        paises.add(nuevoPais.trim())
                        nuevoPais = ""
                    }
                }) {
                    Text("Agregar")
                }
            }

            // LazyColumn con la lista de países
            LazyColumn {
                items(paises) { pais ->
                    CountryCard(
                        pais = pais,
                        esFavorito = favoritos.contains(pais),
                        onDetalles = {
                            Toast.makeText(context, pais, Toast.LENGTH_SHORT).show()
                        },
                        onFavorito = {
                            if (favoritos.contains(pais)) {
                                favoritos.remove(pais)
                            } else {
                                favoritos.add(pais)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CountryCard(
    pais: String,
    esFavorito: Boolean,
    onDetalles: () -> Unit,
    onFavorito: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, if (esFavorito) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = if (esFavorito)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = pais,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                letterSpacing = 0.5.sp,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = onDetalles,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Text("Detalles")
            }

            OutlinedButton(onClick = onFavorito) {
                Text(if (esFavorito) "♥" else "♡")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFavoritos(
    favoritos: List<String>,
    onVolver: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Favoritos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                navigationIcon = {
                    TextButton(onClick = onVolver) {
                        Text("← Volver", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            )
        }
    ) { padding ->
        if (favoritos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No tienes favoritos aún", fontSize = 18.sp)
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(favoritos) { pais ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Text(
                            text = pais,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}