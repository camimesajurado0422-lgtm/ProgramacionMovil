package com.example.myapplication5

import android.os.Bundle
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import coil.compose.AsyncImage
import com.example.myapplication5.ui.theme.MyApplication5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication5Theme {
                var pantalla by remember { mutableStateOf("login") }

                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    when (pantalla) {
                        "login" -> LoginScreen(
                            modifier = Modifier.padding(padding),
                            onLoginSuccess = { pantalla = "registro" }
                        )
                        "registro" -> RegistroScreen(
                            modifier = Modifier.padding(padding),
                            onLogout = { pantalla = "login" },
                            onIrAGalla = { pantalla = "galla" }
                        )
                        "galla" -> GallaScreen(
                            modifier = Modifier.padding(padding),
                            onBack = { pantalla = "registro" }
                        )
                    }
                }
            }
        }
    }
}

// --- 1. PANTALLA DE LOGIN ---
@Composable
fun LoginScreen(modifier: Modifier = Modifier, onLoginSuccess: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF0F2F5))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido", style = MaterialTheme.typography.headlineLarge, color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(value = usuario, onValueChange = { usuario = it }, label = { Text("Usuario") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Contraseña") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                if (usuario.trim() == "admin" && password.trim() == "1234") onLoginSuccess()
                else mensaje = "❌ Credenciales incorrectas"
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
        ) {
            Text("Iniciar Sesión", fontSize = 18.sp)
        }
        if (mensaje.isNotEmpty()) {
            Text(mensaje, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 16.dp))
        }
    }
}

// --- 2. PANTALLA DE REGISTRO ---
@Composable
fun RegistroScreen(modifier: Modifier = Modifier, onLogout: () -> Unit, onIrAGalla: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var sexo by remember { mutableStateOf("Masculino") }
    var resultado by remember { mutableStateOf("") }

    LazyColumn(modifier = modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        item {
            Text("Formulario de Registro", style = MaterialTheme.typography.headlineSmall, color = Color(0xFF388E3C))
            Spacer(Modifier.height(20.dp))
        }
        item {
            OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre Completo") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
        }
        item {
            Text("Sexo:", modifier = Modifier.fillMaxWidth())
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(sexo == "Masculino", onClick = { sexo = "Masculino" })
                Text("M")
                Spacer(Modifier.width(20.dp))
                RadioButton(sexo == "Femenino", onClick = { sexo = "Femenino" })
                Text("F")
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            Button(onClick = { onIrAGalla() }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800))) {
                Text("Ir a Pantalla Galla")
            }
            Spacer(Modifier.height(12.dp))
        }
        item {
            Button(onClick = { resultado = "Registrado: $nombre ($sexo)" }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C))) {
                Text("Registrar")
            }
        }
        if (resultado.isNotEmpty()) {
            item { Text(resultado, modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold) }
        }
        item {
            TextButton(onClick = onLogout) { Text("Cerrar Sesión", color = Color.Red) }
        }
    }
}

// --- 3. PANTALLA: GALLA (CÓDIGO REFORZADO) ---
@Composable
fun GallaScreen(modifier: Modifier = Modifier, onBack: () -> Unit) {
    val context = LocalContext.current
    var comentarios by remember { mutableStateOf("") }
    var showPopup by remember { mutableStateOf(false) }

    // INICIALIZACIÓN ULTRA-REFORZADA QUE ME PEDISTE
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.fromUri("https://www.w3schools.com/html/mov_bbb.mp4")
            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true // Autoplay para confirmar que funciona
            repeatMode = Player.REPEAT_MODE_ONE
        }
    }

    // Liberación de memoria al salir
    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.stop()
            exoPlayer.release()
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier = modifier.fillMaxSize()) {
            // ENCABEZADO CON IMAGEN REAL (Nueva URL)
            AsyncImage(
                model = "https://images.unsplash.com/photo-1614850523296-d8c1af93d400?q=80&w=600&h=200&auto=format&fit=crop",
                contentDescription = "Banner",
                modifier = Modifier.fillMaxWidth().height(150.dp),
                contentScale = ContentScale.Crop
            )

            LazyColumn(
                modifier = Modifier.weight(1f).padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(
                        "Reproductor Multimedia",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(12.dp))

                    // REPRODUCTOR DE VIDEO (VERSIÓN DE ALTA COMPATIBILIDAD)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .background(Color.Black)
                    ) {
                        AndroidView(
                            factory = { ctx ->
                                PlayerView(ctx).apply {
                                    player = exoPlayer
                                    useController = true
                                    setBackgroundColor(android.graphics.Color.BLACK)
                                    layoutParams = FrameLayout.LayoutParams(
                                        ViewGroup.LayoutParams.MATCH_PARENT,
                                        ViewGroup.LayoutParams.MATCH_PARENT
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxSize(),
                            update = { view ->
                                view.player = exoPlayer
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // ÁREA DE TEXTO
                    OutlinedTextField(
                        value = comentarios,
                        onValueChange = { comentarios = it },
                        label = { Text("Escribe tus notas aquí") },
                        placeholder = { Text("¿Qué opinas del video?") },
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        maxLines = 5
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(onClick = { showPopup = true }, modifier = Modifier.fillMaxWidth()) {
                        Text("Mostrar Información Extra")
                    }
                }
            }

            // FOOTER
            Surface(modifier = Modifier.fillMaxWidth(), color = Color(0xFFE1BEE7)) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("IUE - 2026", style = MaterialTheme.typography.labelMedium)
                    Spacer(Modifier.weight(1f))
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            }
        }

        if (showPopup) {
            AlertDialog(
                onDismissRequest = { showPopup = false },
                confirmButton = { Button(onClick = { showPopup = false }) { Text("OK") } },
                title = { Text("Detalle") },
                text = { Text("Comentario guardado: $comentarios") }
            )
        }
    }}