package com.tiktokreborn.app

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView

data class Reel(val id: String, val title: String, val creator: String, val url: String)

private val demoReels = listOf(
    Reel("bbb", "Big Buck Bunny · демо-видео", "@reborn_demo", "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
    Reel("elephants", "Elephants Dream · демо-видео", "@open_movies", "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
    Reel("sintel", "Sintel · демо-видео", "@blender", "https://storage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Color(0xFF08090D), surface = Color(0xFF151720),
                primary = Color(0xFF55E6D0), secondary = Color(0xFFFF6B9D)
            )) { RebornApp() }
        }
    }
}

@Composable
private fun RebornApp() {
    var settingsOpen by remember { mutableStateOf(false) }
    var regionSwitcher by remember { mutableStateOf(false) }
    var proxyManager by remember { mutableStateOf(false) }
    var antiRepeat by remember { mutableStateOf(true) }
    var muted by remember { mutableStateOf(true) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val player = remember {
        ExoPlayer.Builder(context).build().apply { repeatMode = Player.REPEAT_MODE_ONE; volume = 0f }
    }
    val pagerState = rememberPagerState(pageCount = { demoReels.size })

    LaunchedEffect(pagerState.currentPage) {
        player.setMediaItem(MediaItem.fromUri(Uri.parse(demoReels[pagerState.currentPage].url)))
        player.prepare()
        player.playWhenReady = true
    }
    LaunchedEffect(muted) { player.volume = if (muted) 0f else 1f }

    DisposableEffect(lifecycleOwner, player) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> player.pause()
                Lifecycle.Event.ON_RESUME -> if (!settingsOpen) player.play()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer); player.release() }
    }

    Box(Modifier.fillMaxSize().background(Color.Black)) {
        if (settingsOpen) {
            Column(Modifier.fillMaxSize().background(Color(0xFF08090D)).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("REBORN SETTINGS", color = Color.White, fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Spacer(Modifier.weight(1f))
                    TextButton(onClick = { settingsOpen = false }) { Text("Закрыть") }
                }
                ModuleToggle("Region Switcher", "Экспериментальная настройка региона", regionSwitcher) { regionSwitcher = it }
                ModuleToggle("Proxy Manager", "Параметры сетевого прокси (пока UI-заготовка)", proxyManager) { proxyManager = it }
                ModuleToggle("Anti-Repeat", "Фильтр повторов в локально доступном списке", antiRepeat) { antiRepeat = it }
                Text("Сейчас лента содержит только демонстрационные открытые видео. Эти настройки пока не меняют регион аккаунта и не подключают закрытые API TikTok.", color = Color(0xFF9CA3AF), fontSize = 12.sp)
                Text("TIKTOK REBORN · 1.0.0-dev", color = Color(0xFF55E6D0), fontSize = 12.sp)
            }
        } else {
            VerticalPager(state = pagerState, modifier = Modifier.fillMaxSize(), key = { demoReels[it].id }) { page ->
                val reel = demoReels[page]
                Box(Modifier.fillMaxSize()) {
                    if (page == pagerState.currentPage) {
                        val activePlayer = player
                        AndroidView(
                            factory = { ctx ->
                                PlayerView(ctx).also { view ->
                                    view.setPlayer(activePlayer)
                                    view.useController = false
                                    view.resizeMode = AspectRatioFrameLayout.RESIZE_MODE_ZOOM
                                }
                            },
                            update = { view -> view.setPlayer(activePlayer) },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0f to Color(0x33000000), 0.55f to Color.Transparent, 1f to Color(0xCC000000))))
                    Row(Modifier.fillMaxWidth().statusBarsPadding().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text("TIKTOK ", color = Color.White, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("REBORN", color = Color(0xFF55E6D0), fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { settingsOpen = true }) { Icon(Icons.Default.Tune, contentDescription = "Настройки", tint = Color.White) }
                    }
                    Column(Modifier.align(Alignment.BottomStart).fillMaxWidth(0.78f).navigationBarsPadding().padding(start = 18.dp, bottom = 22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(reel.creator, color = Color.White, fontWeight = FontWeight.Bold)
                        Text(reel.title, color = Color.White, fontSize = 14.sp)
                        Text("Открытый демонстрационный контент · не TikTok", color = Color.LightGray, fontSize = 11.sp)
                    }
                    Column(Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(end = 12.dp, bottom = 28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(18.dp)) {
                        ActionIcon(Icons.Default.FavoriteBorder, "Лайк")
                        ActionIcon(Icons.Default.Message, "Комментарии")
                        ActionIcon(Icons.Default.Share, "Поделиться")
                        TextButton(onClick = { muted = !muted }) { Text(if (muted) "ЗВУК ВЫКЛ" else "ЗВУК ВКЛ", color = Color.White, fontSize = 9.sp) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = Color.White, modifier = Modifier.size(29.dp))
        Text(label, color = Color.White, fontSize = 10.sp)
    }
}

@Composable
private fun ModuleToggle(title: String, description: String, enabled: Boolean, onEnabledChange: (Boolean) -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF151720)), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
                Text(description, color = Color(0xFF9CA3AF), fontSize = 11.sp)
            }
            Switch(checked = enabled, onCheckedChange = onEnabledChange)
        }
    }
}
