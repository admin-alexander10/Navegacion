package com.example.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navegacion.ui.theme.NavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacionTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("screen_a") { ScreenA(navController) }
        composable("screen_b") { ScreenB(navController) }
        composable("screen_a_detail") { ScreenADetail(navController) }
        composable("screen_b_detail/{data}") { backStackEntry ->
            val data = backStackEntry.arguments?.getString("data") ?: ""
            ScreenBDetail(navController, data)
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Pantalla Principal", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { navController.navigate("screen_a") }) {
                Text(text = "Ir a Pantalla A")
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { navController.navigate("screen_b") }) {
                Text(text = "Ir a Pantalla B")
            }
        }
    }
}

@Composable
fun ScreenA(navController: NavController) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Pantalla A", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { navController.navigate("screen_a_detail") }) {
                Text(text = "Ir a Detalle A")
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Volver")
            }
        }
    }
}

@Composable
fun ScreenB(navController: NavController) {
    var textValue by remember { mutableStateOf("") }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Pantalla B", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(20.dp))
            
            TextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = { Text("Escribe algo aquí") },
                modifier = Modifier.padding(16.dp)
            )
            
            Spacer(modifier = Modifier.height(10.dp))
            
            Button(onClick = { 
                if (textValue.isNotBlank()) {
                    navController.navigate("screen_b_detail/$textValue")
                }
            }) {
                Text(text = "Enviar a Detalle B")
            }
            
            Spacer(modifier = Modifier.height(10.dp))
            
            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Volver")
            }
        }
    }
}

@Composable
fun ScreenADetail(navController: NavController) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Detalle de Pantalla A", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Volver")
            }
        }
    }
}

@Composable
fun ScreenBDetail(navController: NavController, data: String) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Detalle de Pantalla B", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(20.dp))
            
            Text(text = "Información recibida:", fontSize = 18.sp)
            Text(text = "hola, $data", fontSize = 22.sp, modifier = Modifier.padding(16.dp))
            
            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text(text = "Volver")
            }
        }
    }
}
