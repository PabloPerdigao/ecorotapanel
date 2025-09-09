


import com.example.ecorotapanel.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ecorotapanel.ui.theme.EcoRotaPanelTheme

import androidx.compose.ui.res.painterResource



class MapPanelScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcoRotaPanelTheme {
                Scaffold { innerPadding ->

                    MapPanelScreen(
                        query = "",
                        onQueryChange = {},
                        onSendLocation = {},
                        onRequestHelp = {},
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun MapPanelScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    onSendLocation: () -> Unit,
    onRequestHelp: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .background(Color(0xFFF7F7F2))
            .padding(16.dp)
    ) {
        // Barra de busca + avatar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp,),
            verticalAlignment = Alignment.CenterVertically



        ) {
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Pesquisar no mapa") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(Modifier.width(8.dp))

            IconButton(
                onClick = { /* abrir perfil */ },
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {
                Icon(Icons.Default.Person, contentDescription = "Avatar")
            }
        }

        Spacer(Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.thelightai),
                contentDescription = "Logo EcoRota",
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(24.dp)
                    .padding(end = 8.dp)
            )

            Text(
                text = "EcoRota sugere",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5B5B4B)
            )
        }
        Spacer(Modifier.height(8.dp))
        SuggestionCard()

        Spacer(Modifier.height(16.dp))

        // Camadas
        SectionHeader("Camadas e detalhes do mapa", actionText = "Mais")
        Spacer(Modifier.height(8.dp))
        LayersRow()

        Spacer(Modifier.height(16.dp))

        // Pesquisas recentes
        SectionHeader("Atividades & Pesquisas Recentes")
        Spacer(Modifier.height(8.dp))
        RecentSearchItem(
            title = "Caminho mais perto para o metrô • 350 m",
            subtitle = "Local acessível",
            subtitleColor = Color(0xFF2E7D32)
        )
        Divider()
        RecentSearchItem(
            title = "Rua Sequencial I, Bairro 3 • 750 m",
            subtitle = "Horta comunitária",
            subtitleColor = Color(0xFF984F3D)
        )

        Spacer(Modifier.height(16.dp))

        // Alertas
        SectionHeader("Observações & Alertas da comunidade")
        Spacer(Modifier.height(8.dp))
        AlertCard()
        Spacer(Modifier.height(8.dp))
        AddAlertButton(onClick = { /* ação ao clicar no botão */ })

        Spacer(Modifier.height( 12.dp))

        // Ações finais
        Button(
            onClick = onSendLocation,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C4A2C)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Enviar Localização")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onRequestHelp,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF3C4A2C))
        ) {
            Text("Solicitar Ajuda")
        }
    }
}

@Composable
fun SuggestionCard() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Spacer(Modifier.width(12.dp))

            Icon(
                painter = painterResource(id = R.drawable.baseline_accessible_24),
                contentDescription = "Ícone acessibilidade",
                tint = Color(0xFF414833),
                modifier = Modifier
                    .size(42.dp)
                    .padding(end = 8.dp)
            )
            Spacer(Modifier.width(8.dp))
            Column {
                Text("Caminho acessível: 5min - 15m", fontWeight = FontWeight.Bold, color = Color(0xFF414833))
                Text("Vire à direita e siga Av. Prin. II por 95m", fontSize = 13.sp)
            }
        }
    }
}



@Composable
fun SectionHeader(title: String, actionText: String? = null) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF414833))
            if (actionText != null) {
                Text(actionText, color = Color(0xFF414833), fontSize = 13.sp)
            }
        }
}

@Composable
fun LayersRow() {

    Surface(shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth()) {


    Row(

        modifier = Modifier.fillMaxWidth() .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,

    ) {


        LayerChip(
            "EcoPontos",
            "Ativado",
            Color(0xFF7F4F24),
            iconResId = R.drawable.eco_icon
        )
        LayerChip(
            "Acessibilidade",
            "Ativado",
            Color(0xFF656D4A),
            iconResId = R.drawable.baseline_accessible_24
        )
        LayerChip(
            "Bicicletário",
            "Desativado",
            Color.LightGray,
            iconResId = R.drawable.bicycle
        )
    }
    }
}
@Composable
fun RecentSearchItem(title: String, subtitle: String, subtitleColor: Color) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth()

    )
    {

        Column(modifier = Modifier.padding( 12.dp),
            ) {
            Text(title, fontWeight = FontWeight.Medium, color = Color(0xFF414833))
            Text(subtitle, fontSize = 13.sp, color = subtitleColor)


        }
    }
}

@Composable
fun LayerChip(
    title: String,
    status: String,
    color: Color,
    iconResId: Int
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(

            shape = CircleShape,
            color = color.copy(alpha = 0.2f),
            modifier = Modifier.size(64.dp)

        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    painter = painterResource(id = iconResId),
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(title)
        Text(status, fontSize = 12.sp, color = color)
    }
}


@Composable
fun AlertCard() {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically) {

        Icon(
            painter = painterResource(id = R.drawable.ic_danger),
            contentDescription = "Logo EcoRota",
            tint = Color.Unspecified,
            modifier = Modifier
                .size(40.dp)

        )

        Column(modifier = Modifier.padding(top = 0.dp, bottom = 0.dp, start = 8.dp)) {
            Text("Elevador do metrô Y em manutenção", fontWeight = FontWeight.Bold, color = Color(0xFF414833))
            Text("válido até 05/09", fontSize = 13.sp)
        }

        }

    }
}

@Composable
fun AddAlertButton(onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 1.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth().padding(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding( top = 8.dp, bottom = 8.dp, start = 14.dp, end = 12.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp),
                shape = RoundedCornerShape(8.dp),
                elevation = null,
                modifier = Modifier.wrapContentSize()
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.add_btn),
                    contentDescription = "Adicionar alerta",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text("Adicionar alerta", color = Color(0xFF414833))
            }
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MapPanelScreenPreview() {
    var query by remember { mutableStateOf("") }
    MapPanelScreen(
        query = query,
        onQueryChange = { query = it },
        onSendLocation = {},
        onRequestHelp = {}
    )

}
