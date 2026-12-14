package ua.pasatigi.rp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF101820)
private val Background = Color(0xFF0B1117)
private val SurfaceDark = Color(0xFF17232D)
private val Gold = Color(0xFFD7B46A)
private val SecondaryText = Color(0xFFAAB5BF)

data class RpServer(val name: String, val status: String, val players: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PasatigiLauncher() }
    }
}

@Composable
fun PasatigiLauncher() {
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf("PASATIGI | UKRAINE 01") }
    val context = LocalContext.current
    val servers = listOf(
        RpServer("PASATIGI | UKRAINE 01", "Очікує запуску", "—"),
        RpServer("PASATIGI | UKRAINE 02", "Незабаром", "—")
    )
    MaterialTheme(colorScheme = darkColorScheme(
        background = Background, surface = SurfaceDark,
        primary = Gold, onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    NavigationBarItem(tab == 0, { tab = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Головна") })
                    NavigationBarItem(tab == 1, { tab = 1 }, icon = { Icon(Icons.Default.Dns, null) }, label = { Text("Сервери") })
                    NavigationBarItem(tab == 2, { tab = 2 }, icon = { Icon(Icons.Default.Campaign, null) }, label = { Text("Новини") })
                    NavigationBarItem(tab == 3, { tab = 3 }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Налаштування") })
                }
            }
        ) { padding ->
            when (tab) {
                0 -> Home(selected, { Toast.makeText(context, "Ігровий клієнт ще не підключено.", Toast.LENGTH_LONG).show() }, Modifier.padding(padding))
                1 -> Servers(servers, selected, { selected = it }, Modifier.padding(padding))
                2 -> News(Modifier.padding(padding))
                else -> SettingsPage(Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun BrandHeader() {
    Row(Modifier.fillMaxWidth().padding(bottom = 26.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(48.dp).background(Gold, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Text("P", color = Ink, fontSize = 29.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.width(13.dp))
        Column {
            Text("PASATIGI RP", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.4.sp)
            Text("UKRAINIAN ROLEPLAY", color = SecondaryText, fontSize = 9.sp, letterSpacing = 2.1.sp)
        }
        Spacer(Modifier.weight(1f))
        Text("V 1.0", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun Home(server: String, onPlay: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 22.dp)) {
        BrandHeader()
        Text("Твій світ.", fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text("Твої правила.", fontSize = 34.sp, color = Gold, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(9.dp))
        Text("Український RolePlay починається тут.", color = SecondaryText, fontSize = 14.sp)
        Spacer(Modifier.height(28.dp))
        Surface(color = SurfaceDark, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("ОБРАНИЙ СЕРВЕР", color = SecondaryText, fontSize = 10.sp, letterSpacing = 1.8.sp)
                Spacer(Modifier.height(10.dp))
                Text(server, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text("Сервер ще не підключений", color = SecondaryText, fontSize = 12.sp)
                Spacer(Modifier.height(22.dp))
                Button(onClick = onPlay, modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold),
                    shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.PlayArrow, null, tint = Ink)
                    Spacer(Modifier.width(8.dp))
                    Text("ГРАТИ", color = Ink, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard("ПРОЄКТ", "PASATIGI RP", Modifier.weight(1f))
            InfoCard("ВЕРСІЯ", "1.0.0", Modifier.weight(1f))
        }
        Spacer(Modifier.height(25.dp))
        Text("ОГОЛОШЕННЯ", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.8.sp)
        Spacer(Modifier.height(9.dp))
        Surface(color = SurfaceDark, shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, null, tint = Gold)
                Spacer(Modifier.width(12.dp))
                Text("Проєкт готується до запуску. Новини з'являться тут.", color = SecondaryText, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun InfoCard(title: String, value: String, modifier: Modifier = Modifier) {
    Surface(color = SurfaceDark, shape = RoundedCornerShape(15.dp), modifier = modifier) {
        Column(Modifier.padding(15.dp)) {
            Text(title, color = SecondaryText, fontSize = 10.sp, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(7.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

@Composable
private fun Servers(list: List<RpServer>, selected: String, onSelect: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        BrandHeader()
        Text("Ігрові сервери", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("Обери сервер PASATIGI RP.", color = SecondaryText)
        Spacer(Modifier.height(18.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(list) { server ->
                Surface(color = SurfaceDark, shape = RoundedCornerShape(17.dp),
                    modifier = Modifier.fillMaxWidth().clickable { onSelect(server.name) }) {
                    Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(server.name, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(5.dp))
                            Text("${server.status} • Гравців: ${server.players}", color = SecondaryText, fontSize = 12.sp)
                        }
                        if (selected == server.name) Icon(Icons.Default.CheckCircle, null, tint = Gold)
                        else TextButton(onClick = { onSelect(server.name) }) { Text("Обрати", color = Gold) }
                    }
                }
            }
        }
    }
}

@Composable
private fun News(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        BrandHeader()
        Text("Новини", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(14.dp))
        Surface(color = SurfaceDark, shape = RoundedCornerShape(17.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text("PASATIGI RP готується до запуску", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Тут публікуватимуться новини, анонси та оновлення проєкту.", color = SecondaryText, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun SettingsPage(modifier: Modifier = Modifier) {
    var notifications by remember { mutableStateOf(true) }
    Column(modifier.fillMaxSize().padding(20.dp)) {
        BrandHeader()
        Text("Налаштування", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Surface(color = SurfaceDark, shape = RoundedCornerShape(15.dp)) {
            Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Сповіщення", modifier = Modifier.weight(1f))
                Switch(notifications, { notifications = it })
            }
        }
        Spacer(Modifier.height(15.dp))
        Text("PASATIGI RP Launcher • 1.0.0", color = SecondaryText, fontSize = 12.sp)
        Text("Демо-версія лаунчера. Ігровий клієнт та сервер поки не підключені.", color = SecondaryText, fontSize = 12.sp)
    }
}
