package com.kiipwithfais.app

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

// Warna diambil dari dancheong: biru tua, hijau giok, merah bata
private val warna = lightColorScheme(
    primary = Color(0xFF1F3A68), secondary = Color(0xFF0F766E), tertiary = Color(0xFFB23A48),
    background = Color(0xFFF7F9FA), surface = Color(0xFFF7F9FA),
    secondaryContainer = Color(0xFFCFEAE5)
)

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        tts = TextToSpeech(this) { if (it == TextToSpeech.SUCCESS) tts?.language = Locale.KOREAN }
        setContent { MaterialTheme(colorScheme = warna) { App { tts?.speak(it, TextToSpeech.QUEUE_FLUSH, null, it) } } }
    }

    override fun onDestroy() { tts?.shutdown(); super.onDestroy() }
}

@Composable
fun App(ucap: (String) -> Unit) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val menu = listOf("집" to "Beranda", "책" to "Kamus", "한" to "Hangul", "더" to "Lainnya")
    Scaffold(bottomBar = {
        NavigationBar {
            menu.forEachIndexed { i, (ikon, nama) ->
                NavigationBarItem(selected = tab == i, onClick = { tab = i },
                    icon = { Text(ikon, fontSize = 18.sp) }, label = { Text(nama) })
            }
        }
    }) { pad ->
        Column(Modifier.padding(pad).padding(horizontal = 16.dp)) {
            Text(if (tab == 0) "KIIP WITH FAIS" else menu[tab].second,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 16.dp))
            when (tab) {
                0 -> Beranda(ucap)
                1 -> Kamus(ucap)
                2 -> Hangul(ucap)
                else -> LazyColumn { items(modul) { ListItem(headlineContent = { Text(it) }, supportingContent = { Text("Segera hadir") }) } }
            }
        }
    }
}

@Composable
fun Beranda(ucap: (String) -> Unit) {
    Text("Kosakata hari ini", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))
    KartuKata(kamus[(System.currentTimeMillis() / 86_400_000L % kamus.size).toInt()], ucap)
}

@Composable
fun Kamus(ucap: (String) -> Unit) {
    var cari by rememberSaveable { mutableStateOf("") }
    val hasil = kamus.filter { k -> listOf(k.ko, k.roma, k.id).any { it.contains(cari.trim(), ignoreCase = true) } }
    OutlinedTextField(cari, { cari = it }, Modifier.fillMaxWidth(), singleLine = true,
        label = { Text("Cari Korea atau Indonesia") })
    Spacer(Modifier.height(8.dp))
    if (hasil.isEmpty()) Text("Kata belum ada. Coba kata lain.")
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) { items(hasil) { KartuKata(it, ucap) } }
}

@Composable
fun KartuKata(k: Kata, ucap: (String) -> Unit) {
    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(k.ko, style = MaterialTheme.typography.headlineSmall)
            Text("${k.roma} · ${k.id}")
            Text(k.contoh, Modifier.padding(top = 8.dp))
            Text(k.arti, color = MaterialTheme.colorScheme.secondary)
            Row {
                TextButton(onClick = { ucap(k.ko) }) { Text("Dengar kata") }
                TextButton(onClick = { ucap(k.contoh) }) { Text("Dengar kalimat") }
            }
        }
    }
}

@Composable
fun Hangul(ucap: (String) -> Unit) {
    Text("Ketuk huruf untuk mendengar.", Modifier.padding(bottom = 8.dp))
    LazyVerticalGrid(GridCells.Fixed(4), horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(hangul) { (huruf, bunyi) ->
            ElevatedCard(Modifier.clickable { ucap(huruf) }) {
                Column(Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(huruf, fontSize = 32.sp); Text(bunyi)
                }
            }
        }
    }
}
