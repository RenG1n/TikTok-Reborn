package com.tiktokreborn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Color(0xFF08090D),
                surface = Color(0xFF151720),
                primary = Color(0xFF55E6D0),
                secondary = Color(0xFFFF6B9D)
            )) {
                RebornApp()
            }
        }
    }
}

@Composable
private fun RebornApp() {
    var showSettings by remember { mutableStateOf(false) }
    var regionSwitcher by remember { mutableStateOf(false) }
    var proxyManager by remember { mutableStateOf(false) }
    var repeatFilter by remember { mutableStateOf(true) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF08090D)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("TIKTOK", color = Color.White, fontSize = 13.sp, letterSpacing = 3.sp)
                    Text("REBORN", color = Color(0xFF55E6D0), fontSize = 27.sp, fontWeight = FontWeight.Black)
                }
                Button(onClick = { showSettings = !showSettings }) {
                    Icon(Icons.Default.Tune, contentDescription = "Settings")
                    Text("  Reborn")
                }
            }

            if (showSettings) {
                Text("МОДУЛИ REBORN", color = Color.White, fontWeight = FontWeight.Bold)
                ModuleToggle("Region Switcher", "Экспериментальная настройка региона", regionSwitcher) { regionSwitcher = it }
                ModuleToggle("Proxy Manager", "Настройка сетевого прокси", proxyManager) { proxyManager = it }
                ModuleToggle("Anti-Repeat", "Локальная фильтрация повторов", repeatFilter) { repeatFilter = it }
                Text(
                    "Регион и прокси не гарантируют изменение серверного региона аккаунта или рекомендаций TikTok.",
                    color = Color(0xFF9CA3AF),
                    fontSize = 12.sp
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f)
                        .background(
                            Brush.linearGradient(listOf(Color(0xFF17252A), Color(0xFF241522), Color(0xFF10131C))),
                            RoundedCornerShape(28.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("✦", color = Color(0xFF55E6D0), fontSize = 54.sp)
                        Text("YOUR FEED, REIMAGINED", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Основа приложения готова к развитию", color = Color(0xFFB8BEC9), fontSize = 13.sp)
                        Spacer(Modifier.height(18.dp))
                        Text("Демо-экран · контент TikTok пока не подключён", color = Color(0xFF8C93A1), fontSize = 11.sp)
                    }
                }
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF151720)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("REBORN STATUS", color = Color(0xFF55E6D0), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text("Версия 1.0.0-dev", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Android 10–17 · Kotlin + Compose", color = Color(0xFF9CA3AF), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuleToggle(
    title: String,
    description: String,
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF151720)),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(description, color = Color(0xFF9CA3AF), fontSize = 11.sp)
            }
            Switch(checked = enabled, onCheckedChange = onEnabledChange)
        }
    }
}
