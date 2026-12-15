package com.iosphere.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

private val Ink = Color(0xFF101116)
private val Panel = Color(0xFF252A34)
private val Muted = Color(0xFF9CA3B2)
private val Accent = Color(0xFF9CCBFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.statusBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        setContent { SphereApp() }
    }
}

private data class AppTile(val title: String, val icon: ImageVector, val color: Color)

@Composable
private fun SphereApp() {
    var arabic by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<String?>(null) }
    val apps = listOf(
        AppTile(if (arabic) "الهاتف" else "Phone", Icons.Rounded.Call, Color(0xFF39C879)),
        AppTile(if (arabic) "الرسائل" else "Messages", Icons.Rounded.ChatBubble, Color(0xFF36C978)),
        AppTile(if (arabic) "الصور" else "Photos", Icons.Rounded.PhotoLibrary, Color(0xFFB17BEA)),
        AppTile(if (arabic) "الكاميرا" else "Camera", Icons.Rounded.CameraAlt, Color(0xFF777D8A)),
        AppTile(if (arabic) "الملاحظات" else "Notes", Icons.Rounded.Notes, Color(0xFFE5C45D)),
        AppTile(if (arabic) "الساعة" else "Clock", Icons.Rounded.AccessTime, Color(0xFF7DA9E8)),
        AppTile(if (arabic) "الملفات" else "Files", Icons.Rounded.Folder, Color(0xFF5BA7E8)),
        AppTile(if (arabic) "الإعدادات" else "Settings", Icons.Rounded.Settings, Color(0xFF9298A5))
    )
    MaterialTheme(colorScheme = darkColorScheme(background = Ink, surface = Panel, primary = Accent)) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(
                Modifier.fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color(0xFF252B3A), Ink, Color(0xFF11131A))))
                    .statusBarsPadding().navigationBarsPadding().padding(horizontal = 22.dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(top = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(if (arabic) "مرحباً" else "Hello", color = Muted, fontSize = 15.sp)
                        Text("iOSphere", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    }
                    IconButton(onClick = { arabic = !arabic }) {
                        Icon(Icons.Rounded.Translate, contentDescription = "Change language", tint = Color.White)
                    }
                }
                Spacer(Modifier.height(28.dp))
                Text(if (arabic) "التطبيقات" else "Your Apps", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(16.dp))
                Column(verticalArrangement = Arrangement.spacedBy(22.dp)) {
                    apps.chunked(4).forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            row.forEach { app ->
                                Column(Modifier.weight(1f).clickable { selected = app.title },
                                    horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(Modifier.size(58.dp).clip(RoundedCornerShape(17.dp)).background(app.color),
                                        contentAlignment = Alignment.Center) {
                                        Icon(app.icon, contentDescription = app.title, tint = Color.White, modifier = Modifier.size(29.dp))
                                    }
                                    Spacer(Modifier.height(7.dp))
                                    Text(app.title, color = Color.White, fontSize = 11.sp, maxLines = 1)
                                }
                            }
                            repeat(4 - row.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                selected?.let { appName ->
                    Card(colors = CardDefaults.cardColors(containerColor = Panel),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                        Column(Modifier.padding(18.dp)) {
                            Text(appName, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(if (arabic) "دي شاشة تجريبية. الوظائف الحقيقية هتضاف في إصدارات لاحقة."
                                else "This is a placeholder screen. Real app features will be added in later versions.",
                                color = Muted, modifier = Modifier.padding(top = 8.dp))
                            TextButton(onClick = { selected = null }) {
                                Text(if (arabic) "رجوع" else "Back")
                            }
                        }
                    }
                }
                Row(Modifier.fillMaxWidth().padding(bottom = 10.dp)
                    .clip(RoundedCornerShape(28.dp)).background(Color(0xAA303642)).padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.GridView, contentDescription = "Home", tint = Accent)
                    Icon(Icons.Rounded.Search, contentDescription = "Search", tint = Color.White)
                    Icon(Icons.Rounded.Widgets, contentDescription = "Widgets", tint = Color.White)
                }
            }
        }
    }
}
