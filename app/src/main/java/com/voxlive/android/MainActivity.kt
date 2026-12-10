package com.voxlive.android

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

private val Night = Color(0xFF090E1B)
private val Panel = Color(0xFF151E32)
private val Cyan = Color(0xFF56D9E8)
private val Violet = Color(0xFF8B7CFF)

class MainActivity : ComponentActivity() {
    private val requestMic = registerForActivityResult(ActivityResultContracts.RequestPermission()) { }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestMic.launch(Manifest.permission.RECORD_AUDIO)
        }
        setContent { VoxLiveApp() }
    }
}

@Composable
fun VoxLiveApp() {
    var from by remember { mutableStateOf("Español") }
    var to by remember { mutableStateOf("English") }
    var active by remember { mutableStateOf(false) }
    var muted by remember { mutableStateOf(false) }
    var mode by remember { mutableStateOf("Internet") }
    var transcript by remember { mutableStateOf("La traducción en directo aparecerá aquí cuando conectemos el motor de voz.") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Cyan, secondary = Violet,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = Night) {
            Column(
                modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF111D35), Night)))
                    .padding(horizontal = 22.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("VOXLIVE", fontSize = 29.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp, color = Color.White)
                Text("REAL-TIME AI CALL TRANSLATOR", fontSize = 10.sp, letterSpacing = 2.sp, color = Cyan)
                Spacer(Modifier.height(28.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Internet", "SIM").forEach { item ->
                        FilterChip(selected = mode == item, onClick = { mode = item }, label = { Text(item) })
                    }
                }
                Spacer(Modifier.height(20.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(24.dp)) {
                    Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("IDIOMAS DE LA CONVERSACIÓN", color = Cyan, fontSize = 11.sp, letterSpacing = 1.sp)
                        Spacer(Modifier.height(14.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                            LanguagePicker("YO HABLO", from, { from = it }, Modifier.weight(1f))
                            IconButton(onClick = { val old = from; from = to; to = old }) {
                                Icon(Icons.Default.SwapHoriz, contentDescription = "Intercambiar idiomas", tint = Cyan)
                            }
                            LanguagePicker("OTRA PERSONA", to, { to = it }, Modifier.weight(1f))
                        }
                    }
                }
                Spacer(Modifier.height(26.dp))
                Box(
                    Modifier.size(178.dp).background(Color(0xFF172B43), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Box(Modifier.size(138.dp).background(Color(0xFF203D58), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Mic, contentDescription = null, tint = Cyan, modifier = Modifier.size(58.dp))
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text(if (active) "SESIÓN PREPARADA" else "LISTO PARA CONECTAR", color = if (active) Cyan else Color.LightGray, fontWeight = FontWeight.Bold)
                Text(if (active) "Motor de llamadas pendiente de configurar" else "Inicia una sesión de traducción", color = Color.Gray, fontSize = 12.sp)
                Spacer(Modifier.height(22.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("TRANSCRIPCIÓN EN DIRECTO", color = Cyan, fontSize = 10.sp, letterSpacing = 1.sp)
                        Spacer(Modifier.height(8.dp))
                        Text(transcript, color = Color(0xFFD8E1F2), fontSize = 14.sp)
                    }
                }
                Spacer(Modifier.weight(1f))
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    FilledTonalIconButton(onClick = { muted = !muted }, modifier = Modifier.size(58.dp)) {
                        Icon(if (muted) Icons.Default.MicOff else Icons.Default.Mic, contentDescription = "Silenciar")
                    }
                    Button(
                        onClick = { active = !active },
                        modifier = Modifier.height(62.dp).weight(1f),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = if (active) Color(0xFFB63D58) else Color(0xFF087F8C))
                    ) {
                        Icon(if (active) Icons.Default.CallEnd else Icons.Default.Call, contentDescription = null)
                        Spacer(Modifier.width(10.dp))
                        Text(if (active) "FINALIZAR" else "INICIAR", fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    if (mode == "SIM") "La integración SIM depende de las funciones permitidas por Android y el dispositivo." else "Modo Internet: requiere configurar señalización, WebRTC y servicios de traducción.",
                    color = Color.Gray, fontSize = 10.sp, lineHeight = 14.sp
                )
            }
        }
    }
}

@Composable
private fun LanguagePicker(title: String, selected: String, onSelected: (String) -> Unit, modifier: Modifier = Modifier) {
    val languages = listOf("Español", "English", "Français", "Deutsch", "Italiano", "Português", "العربية", "日本語")
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.Gray, fontSize = 9.sp)
        var expanded by remember { mutableStateOf(false) }
        Box {
            TextButton(onClick = { expanded = true }) { Text(selected, color = Color.White, fontWeight = FontWeight.Bold) }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                languages.forEach { language ->
                    DropdownMenuItem(text = { Text(language) }, onClick = { onSelected(language); expanded = false })
                }
            }
        }
    }
}
