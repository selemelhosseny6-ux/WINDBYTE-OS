package com.windbyte.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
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
    WindApp("WindStore", Icons.Default.Store, "Discover official WINDBYTE apps"),
    WindApp("WindChat", Icons.Default.Chat, "Messages and conversations"),
    WindApp("WindMusic", Icons.Default.MusicNote, "Your music library"),
    WindApp("WindMaps", Icons.Default.Map, "Maps and navigation"),
    WindApp("WindCamera", Icons.Default.CameraAlt, "Take photos and videos"),
    WindApp("WindGallery", Icons.Default.PhotoLibrary, "Your photos and videos"),
    WindApp("WindNotes", Icons.Default.Notes, "Write and keep notes"),
    WindApp("WindBrowser", Icons.Default.Language, "Browse the web"),
    WindApp("WindSettings", Icons.Default.Settings, "Device preferences"),
    WindApp("WindClock", Icons.Default.AccessTime, "Clock and alarms"),
    WindApp("WindCalculator", Icons.Default.Calculate, "Quick calculations"),
    WindApp("WindFiles", Icons.Default.Folder, "Manage your files"),
    WindApp("WindWeather", Icons.Default.Cloud, "Weather overview"),
    WindApp("Roblox", Icons.Default.SportsEsports, "Compatibility target; Roblox is not bundled")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WindbyteApp() }
    }
}

@Composable
private fun WindbyteApp() {
    var selectedApp by remember { mutableStateOf<WindApp?>(null) }
    var showAllApps by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val notePreferences = remember(context) {
        context.getSharedPreferences("windnotes", android.content.Context.MODE_PRIVATE)
    }
    var noteText by remember(notePreferences) {
        mutableStateOf(notePreferences.getString("saved_note", "") ?: "")
    }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(true) }
    var installedApps by remember { mutableStateOf(setOf("WindStore", "WindChat", "WindMusic", "WindMaps", "WindCamera", "WindGallery", "WindNotes", "WindBrowser", "WindSettings", "WindClock", "WindCalculator", "WindFiles", "WindWeather")) }

    BackHandler(enabled = selectedApp != null) { selectedApp = null }

    MaterialTheme {
        if (selectedApp == null) {
            HomeScreen(
                showAllApps = showAllApps,
                onToggleApps = { showAllApps = !showAllApps },
                onOpenApp = { selectedApp = it }
            )
        } else {
            AppScreen(
                app = selectedApp!!,
                noteText = noteText,
                onNoteChange = {
                    noteText = it
                    notePreferences.edit().putString("saved_note", it).apply()
                },
                notificationsEnabled = notificationsEnabled,
                onNotificationsChange = { notificationsEnabled = it },
                darkModeEnabled = darkModeEnabled,
                onDarkModeChange = { darkModeEnabled = it },
                installedApps = installedApps,
                onInstall = { name -> installedApps = installedApps + name },
                onBack = { selectedApp = null }
            )
        }
    }
}

@Composable
private fun HomeScreen(
    showAllApps: Boolean,
    onToggleApps: () -> Unit,
    onOpenApp: (WindApp) -> Unit
) {
    val time = remember { SimpleDateFormat("h:mm", Locale.getDefault()).format(Date()) }
    val date = remember { SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date()) }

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
                Text(if (showAllApps) "Home" else "View all", color = Gold, modifier = Modifier.clickable { onToggleApps() })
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
                        modifier = Modifier.clickable { onOpenApp(app) }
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
                val dock = listOf("WindChat", "WindCamera", "WindSettings")
                val icons = listOf(Icons.Default.Chat, Icons.Default.CameraAlt, Icons.Default.Settings, Icons.Default.GridView)
                icons.forEachIndexed { index, icon ->
                    Icon(
                        icon,
                        contentDescription = listOf("Chat", "Camera", "Settings", "Apps")[index],
                        tint = if (index == 3) Gold else Soft,
                        modifier = Modifier.size(25.dp).clickable {
                            if (index == 3) onToggleApps()
                            else onOpenApp(windApps.first { it.name == dock[index] })
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun AppScreen(
    app: WindApp,
    noteText: String,
    onNoteChange: (String) -> Unit,
    notificationsEnabled: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
    darkModeEnabled: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    installedApps: Set<String>,
    onInstall: (String) -> Unit,
    onBack: () -> Unit
) {
    var calculatorInput by remember { mutableStateOf("0") }
    var storeMessage by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().background(Navy).verticalScroll(rememberScrollState()).padding(22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("‹", color = Gold, fontSize = 34.sp, modifier = Modifier.clickable { onBack() }.padding(end = 16.dp))
            Column {
                Text(app.name, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text(app.description, color = Soft.copy(alpha = 0.7f), fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(28.dp))

        when (app.name) {
            "WindNotes" -> {
                Text("QUICK NOTE", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = noteText,
                    onValueChange = onNoteChange,
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    placeholder = { Text("Write something...", color = Soft.copy(alpha = 0.5f)) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = Soft.copy(alpha = 0.4f),
                        cursorColor = Gold
                    )
                )
                Text("Saved automatically on this device.", color = Soft.copy(alpha = 0.65f), fontSize = 11.sp)
            }
            "WindSettings" -> {
                SettingSwitch("Notifications", notificationsEnabled, onNotificationsChange)
                SettingSwitch("Dark appearance", darkModeEnabled, onDarkModeChange)
                InfoPanel("Device", "WINDBYTE ONE X • Prototype")
                InfoPanel("Software", "WINDBYTE OS 1.0 • Development build")
            }
            "WindCalculator" -> {
                Text(calculatorInput, color = Color.White, fontSize = 38.sp, modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(20.dp))
                Spacer(Modifier.height(14.dp))
                val keys = listOf("7", "8", "9", "÷", "4", "5", "6", "×", "1", "2", "3", "−", "C", "0", ".", "+")
                for (row in keys.chunked(4)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { key ->
                            Button(
                                onClick = {
                                    calculatorInput = when (key) {
                                        "C" -> "0"
                                        else -> if (calculatorInput == "0") key else calculatorInput + key
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Panel, contentColor = Gold)
                            ) { Text(key) }
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                }
                Text("Keypad prototype. Calculation logic is still being built.", color = Soft.copy(alpha = 0.65f), fontSize = 11.sp)
            }
            "WindStore" -> {
                Text("OFFICIAL WINDBYTE APPS", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(10.dp))
                windApps.filter { it.name != "Roblox" }.forEach { item ->
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 6.dp).background(Panel, RoundedCornerShape(14.dp)).padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(item.icon, contentDescription = null, tint = Gold)
                        Text(item.name, color = Color.White, modifier = Modifier.weight(1f).padding(start = 10.dp))
                        Text(if (installedApps.contains(item.name)) "Included" else "Install", color = Gold)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Roblox is not part of the official Wind app bundle. Compatibility needs separate testing and distribution approval.", color = Soft.copy(alpha = 0.7f), fontSize = 12.sp)
            }
            "Roblox" -> InfoPanel("Roblox compatibility", "Roblox is not installed or included in this prototype. Compatibility will need to be checked on the eventual Android device.")
            else -> {
                InfoPanel(app.name, "This app has its own WINDBYTE screen. Its full features are planned for a later development milestone.")
                InfoPanel("Development status", "Interface started • Features not connected yet")
            }
        }
    }
}

@Composable
private fun SettingSwitch(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp).background(Panel, RoundedCornerShape(14.dp)).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color.White, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun InfoPanel(title: String, body: String) {
    Column(
        Modifier.fillMaxWidth().padding(vertical = 6.dp).background(Panel, RoundedCornerShape(14.dp)).padding(16.dp)
    ) {
        Text(title, color = Gold, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(5.dp))
        Text(body, color = Soft)
    }
}
