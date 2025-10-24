package com.example.practicareposteria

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicareposteria.ui.theme.PracticaReposteriaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticaReposteriaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppContent(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginContent(navController) }
        composable("menu") { MenuContent(navController) }
        composable("ingredientes") { IngredientesContent(navController) }
        composable(route="ingredientesFormulario") { IngredientesFormularioContent(navController, modifier)}
        composable("postres") { PostresContent(navController) }
        composable(route="postresFormulario") { PostresFormularioContent(navController, modifier)}
    }
}

@Composable
fun LoginContent(navController: NavHostController) {
    val context = LocalContext.current
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = { navController.navigate("menu") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color(0xFF3B82F6)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Menú",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Inicio de Sesión",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Usuario:")
        TextField(
            value = usuario,
            onValueChange = { usuario = it },
            placeholder = { Text("Ingresa tu usuario") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Contraseña:")
        TextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            placeholder = { Text("Ingresa tu contraseña") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (usuario.isBlank() || contrasena.isBlank()) {
                    Toast.makeText(context, "Completa usuario y contraseña", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Bienvenido, $usuario", Toast.LENGTH_SHORT).show()
                    navController.navigate("menu") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            },
            modifier = Modifier.align(Alignment.End),
            colors = ButtonDefaults.buttonColors(Color(0xFFFF66B2))
        ) {
            Text("Iniciar sesión")
        }
    }
}

@Composable
fun MenuContent(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { navController.navigate("login") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Login",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Text("Menú de Repostería", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate("ingredientes") },
            colors = ButtonDefaults.buttonColors(Color(0xFFFF66B2)),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Ingredientes") }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("postres") },
            colors = ButtonDefaults.buttonColors(Color(0xFFFF66B2)),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Postres") }
    }
}

@Composable
fun IngredientesContent(navController: NavHostController) {
    val ingredientes = remember {
        mutableStateListOf(
            Producto(1, "Mantequilla", 100.0, 5),
            Producto(2, "Harina de trigo", 110.0, 10)
        )
    }

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var existencias by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextButton(onClick = { navController.navigate("menu") }) {
            Text("Menú", textDecoration = TextDecoration.Underline)
        }
        Button(
            onClick = { navController.navigate("ingredientesFormulario") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Formulario",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Tabla de Ingredientes", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(ingredientes) { p ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(p.nombre)
                    Text("$${p.precio}")
                    Text("x${p.existencias}")
                }
            }
        }


    }
}

@Composable
fun IngredientesFormularioContent(navController: NavHostController, modifier: Modifier) {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var existencias by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { navController.navigate("ingredientes") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Tablas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Text("Formulario Ingrediente", fontSize = 20.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        Spacer(Modifier.height(16.dp))

        TextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })
        Spacer(Modifier.height(16.dp))

        TextField(value = existencias, onValueChange = { existencias = it }, label = { Text("Existencias") })
        Spacer(Modifier.height(24.dp))

        Button(onClick = { navController.navigate("ingredientesTabla") }, modifier = Modifier.align(Alignment.End)) {
            Text("Enviar")
        }
    }
}
@Composable
fun PostresContent(navController: NavHostController) {
    val postres = remember {
        mutableStateListOf(
            Producto(1, "Pastel de chocolate", 200.0, 3) // id = 1 como pediste
        )
    }

    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var existencias by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextButton(onClick = { navController.navigate("menu") }) {
            Text("Menú", textDecoration = TextDecoration.Underline)
        }
        Button(
            onClick = { navController.navigate("postresFormulario") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Formulario",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Tabla de Postres", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(postres) { p ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(p.nombre)
                    Text("$${p.precio}")
                    Text("x${p.existencias}")
                }
            }
        }
    }
}

@Composable
fun PostresFormularioContent(navController: NavHostController, modifier: Modifier) {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var existencias by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { navController.navigate("postres") },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Blue ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "Tablas",
                style = TextStyle(textDecoration = TextDecoration.Underline),
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Text("Formulario Postre", fontSize = 20.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        Spacer(Modifier.height(16.dp))

        TextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })
        Spacer(Modifier.height(16.dp))

        TextField(value = existencias, onValueChange = { existencias = it }, label = { Text("Existencias") })
        Spacer(Modifier.height(24.dp))

        Button(onClick = { navController.navigate("postresTabla") }, modifier = Modifier.align(Alignment.End)) {
            Text("Enviar")
        }
    }
}

data class Producto(val id: Int, val nombre: String, val precio: Double, val existencias: Int)
@Preview(showBackground = true)
@Composable
fun AppPreview() {
    PracticaReposteriaTheme {
        AppContent()
    }
}