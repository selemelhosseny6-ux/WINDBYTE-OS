package com.windbyte.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Navy = Color(0xFF07152F)
private val Panel = Color(0xFF122747)
private val Gold = Color(0xFFD8B45A)
private val Soft = Color(0xFFEAF0FA)

private data class WindApp(val name: String, val icon: ImageVector, val description: String)

private val windApps = listOf(
    WindApp("WindStore", Icons.Default.Store, "Discover and install apps"),
    WindApp("WindChat", Icons.Default.Chat, "Messages and conversations"),
    WindApp("WindMusic", Icons.Default.MusicNote, "Your music library"),
    WindApp("WindMaps", Icons.Default.Map, "Maps and navigation"),
    WindApp("WindCamera", Icons.Default.CameraAlt, "Take photos and videos"),
    WindApp("WindGallery", Icons.Default.PhotoLibrary, "Your photos and videos"),
    WindApp("WindNotes", Icons.Default.Notes, "Notes and quick ideas"),
    WindApp("WindBrowser", Icons.Default.Language, "Browse the web"),
    WindApp("WindSettings", Icons.Default.Settings, "Device preferences"),
    WindApp("WindClock", Icons.Default.AccessTime, "Clock and alarms"),
    WindApp("WindCalculator", Icons.Default.Calculate, "Calculations"),
    WindApp("WindFiles", Icons.Default.Folder, "Manage your files"),
    WindApp("WindWeather", Icons.Default.Cloud, "Weather overview"),
    WindApp("Roblox", Icons.Default.SportsEsports, "Compatibility target; not bundled")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WindbyteHome() }
    }
}

@Composable
private fun WindbyteHome() {
    var selectedApp by remember { mutableStateOf<WindApp?>(null) }
    var showAllApps by remember { mutableStateOf(false) }
    val time = remember { SimpleDateFormat("h:mm", Locale.getDefault()).format(Date()) }
    val date = remember { SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date()) }

    MaterialTheme {
        Box(Modifier.fillMaxSize().background(Navy).padding(22.dp)) {
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("W", color = Gold, fontSize = 27.sp, fontWeight = FontWeight.Black)
                    Text("WINDBYTE OS 1.0", color = Soft, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Wifi, contentDescription = "Wi-Fi", tint = Soft)
                }
                Spacer(Modifier.height(42.dp))
                Text(time, color = Color.White, fontSize = 58.sp, fontWeight = FontWeight.Light)
                Text(date, color = Soft.copy(alpha = 0.75f), fontSize = 15.sp)
                Spacer(Modifier.height(28.dp))
                Text("Good day.", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                Text("Your world. Your way.", color = Gold, fontSize = 14.sp)
                Spacer(Modifier.height(26.dp))
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(if (showAllApps) "ALL APPS" else "FAVOURITES", color = Soft, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(
                        if (showAllApps) "Home" else "View all",
                        color = Gold,
                        modifier = Modifier.clickable { showAllApps = !showAllApps }
                    )
                }
                Spacer(Modifier.height(14.dp))
                val visibleApps = if (showAllApps) windApps else windApps.take(4)
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(visibleApps) { app ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { selectedApp = app }
                        ) {
                            Box(
                                Modifier.size(58.dp).background(Panel, RoundedCornerShape(19.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(app.icon, contentDescription = app.name, tint = Gold, modifier = Modifier.size(27.dp))
                            }
                            Spacer(Modifier.height(7.dp))
                            Text(app.name, color = Soft, fontSize = 10.sp, maxLines = 1)
                        }
                    }
                }
                Row(
                    Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(24.dp)).padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val dockIcons = listOf(Icons.Default.Phone, Icons.Default.Chat, Icons.Default.CameraAlt, Icons.Default.GridView)
                    dockIcons.forEachIndexed { index, icon ->
                        Icon(
                            icon,
                            contentDescription = listOf("Phone", "Chat", "Camera", "Apps")[index],
                            tint = if (index == 3) Gold else Soft,
                            modifier = Modifier.size(25.dp).clickable {
                                if (index == 3) showAllApps = !showAllApps
                            }
                        )
                    }
                }
            }
            selectedApp?.let { app ->
                AlertDialog(
                    onDismissRequest = { selectedApp = null },
                    containerColor = Panel,
                    title = { Text(app.name, color = Color.White) },
                    text = { Text(app.description, color = Soft) },
                    confirmButton = {
                        TextButton(onClick = { selectedApp = null }) { Text("Close", color = Gold) }
                    }
                )
            }
        }
    }
}
