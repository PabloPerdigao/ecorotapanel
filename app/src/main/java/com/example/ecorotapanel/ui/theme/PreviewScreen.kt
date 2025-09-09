import androidx.compose.foundation.Image
import com.example.ecorotapanel.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.ui.tooling.preview.Preview



@Composable
fun AlertPreviewScreen(
    name: String,
    date: String,
    time: String,
    alertType: String,
    location: String,
    description: String,
    images: List<String>,
    onEdit: () -> Unit,
    onConfirm: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F7))
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.thelightai),
                contentDescription = "Logo EcoRota",
                tint = Color.Unspecified, // mantém as cores originais do PNG
                modifier = Modifier
                    .size(24.dp) // ajuste o tamanho conforme necessário
                    .padding(end = 8.dp)
            )

            Text(
                text = "EcoRota sugere",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5B5B4B)
            )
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

        Spacer(Modifier.height(8.dp))
        SuggestionCard()

        Spacer(Modifier.height(16.dp))

        Spacer(Modifier.height(16.dp))

        // Cadastro de alerta (imagens)
        SectionAlertHeader("Cadastro de Alerta", actionText = "Mais")
        Spacer(Modifier.height(8.dp))




        // Upload mídia
        Surface(
            color = Color(0xff414833),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .background(color = Color.White),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Image(
                    painter = painterResource(id = R.drawable.img_alert),
                    modifier = Modifier.fillMaxWidth(),
                    contentDescription = "logo"
                )
            }


        }

        Spacer(Modifier.height(16.dp))


        Text("Descrição", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF5B5B4B))
        Spacer(Modifier.height(8.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color.White,
            tonalElevation = 1.dp
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Nome", fontWeight = FontWeight.Medium, fontSize = 12.sp, color = Color.Gray)
                        Text(name, fontSize = 14.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("$date $time", fontSize = 12.sp, color = Color.Gray)
                        Icon(
                            painter = painterResource(id = R.drawable.ic_edit),
                            contentDescription = "Editar",
                            tint = Color(0xFF414833),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Tipo de alerta", fontWeight = FontWeight.Medium, fontSize = 12.sp, color = Color.Gray)
                Text(alertType, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text("Local", fontWeight = FontWeight.Medium, fontSize = 12.sp, color = Color.Gray)
                Text(location, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text("Descrição", fontWeight = FontWeight.Medium, fontSize = 12.sp, color = Color.Gray)
                Text(description, fontSize = 14.sp)
            }
        }

        Spacer(Modifier.weight(1f))

        // Botões de ação
        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C4A2C)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Enviar alerta")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onCancel,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Cancelar" , color = Color(0xFF414833))
        }
    }
}

@Composable
fun SectionAlertHeader(title: String, actionText: String? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(id = R.drawable.danger),
                contentDescription = null,
                //tint = Color(0xFFA54738),
                modifier = Modifier
                    .size(28.dp) // ajuste o tamanho conforme necessário
                    .padding(end = 4.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF5B5B4B))
        }
        if (actionText != null) {
            Text(actionText, fontSize = 14.sp, color = Color(0xFF5B5B4B))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertPreviewScreen() {
    AlertPreviewScreen(
        name = "Pablo Perdigão",
        date = "05/09/25",
        time = "15:23",
        alertType = "Local inacessível para cadeirantes",
        location = "Av. principal I",
        description = "O local precisa urgente de uma rampa para possibilitar/facilitar o tráfego de cadeirantes e pessoas com outras deficiências.",
        images = listOf("https://picsum.photos/600/300"),
        onEdit = { /* Navega de volta para edição */ },
        onConfirm = { /* Envia alerta para backend */ },
        onCancel = { /* Cancela envio e volta */ }
    )
}
