package cu.pedritotech.speedcuba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SpeedCubaApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SpeedCubaApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    MaterialTheme {
        Scaffold(
            topBar = { TopAppBar(title = { Text("Speed Cuba") }) },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(selectedTab == 0, { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Speed, null) }, label = { Text("Medir") })
                    NavigationBarItem(selectedTab == 1, { selectedTab = 1 },
                        icon = { Icon(Icons.Default.History, null) }, label = { Text("Historial") })
                }
            }
        ) { padding ->
            if (selectedTab == 0) TestHome(Modifier.padding(padding))
            else HistoryHome(Modifier.padding(padding))
        }
    }
}

@Composable
private fun TestHome(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Mide tu conexión", style = MaterialTheme.typography.headlineSmall)
        Text("Compara la conexión con servidores nacionales e internacionales.")
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Public, null)
                    Text("  Prueba nacional", style = MaterialTheme.typography.titleLarge)
                }
                Text("Servidores cubanos candidatos. La condición de tarifa cero está pendiente de verificación.")
                Text("ETECSA · Antivirus UCLV · Granma", style = MaterialTheme.typography.bodySmall)
                Button({}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                    Text("Disponible tras validar los servidores")
                }
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Speed, null)
                    Text("  Prueba internacional", style = MaterialTheme.typography.titleLarge)
                }
                Text("Medición hacia proveedores externos como Cloudflare y comprobación de conectividad con Google.")
                Button({}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                    Text("Próximamente")
                }
            }
        }
        Text("Las pruebas indicarán el tráfico generado para ayudarte a controlar tu consumo.")
    }
}

@Composable
private fun HistoryHome(modifier: Modifier = Modifier) {
    Surface(modifier.fillMaxSize()) {
        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Historial", style = MaterialTheme.typography.headlineSmall)
            Text("Tus resultados aparecerán aquí cuando habilitemos las mediciones.")
        }
    }
}
