package com.example.ecorotapanel


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun AlertFormScreen(
    onSend: () -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var dateTime by remember { mutableStateOf("") }
    var alertType by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var criticality by remember { mutableStateOf("moderado") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically){
            Icon(
                painter = painterResource(id = R.drawable.danger),
                contentDescription = "Logo EcoRota",
                tint = Color.Unspecified, // mantém as cores originais do PNG
                modifier = Modifier
                    .size(24.dp) // ajuste o tamanho conforme necessário
                    .padding(end = 8.dp)
            )
            Text(
                "Cadastro de Alerta",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }

        // Upload mídia
        Surface(
            color = Color(0xff414833),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .background(color = Color.White),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Row(modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color(0xff414833))) {
                    Text(
                        text = "Adicione sua mídia aqui!",
                        style = TextStyle(
                            textAlign = TextAlign.Center
                        ),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = Color(0xff414833)).padding(2.dp)
                    )

                }

                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically)
                {

                }
                Text("máx 5 evidências", color = Color(0xff656D4A), fontSize = 12.sp)

                Spacer(Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    IconButton(
                        onClick = { /* câmera */ },
                        modifier = Modifier.size(56.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_camera),
                            contentDescription = "Câmera",
                            tint = Color.Unspecified,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    IconButton(onClick = { /* galeria */ }, modifier = Modifier.size(56.dp)) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_gallery),
                            contentDescription = "Galeria",
                            tint = Color.Unspecified,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }
            }
        }

        Text("Formulário", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)

        // Nome + Data
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nome") },
                placeholder = { Text("Insira seu nome completo") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = dateTime,
                onValueChange = { dateTime = it },
                label = { Text("Data e Hora") },
                placeholder = { Text("00:00 dd/mm/ano") },
                modifier = Modifier.weight(1f)
            )
        }

        // Tipo + Criticidade

            OutlinedTextField(
                value = alertType,
                onValueChange = { alertType = it },
                label = { Text("Tipo de alerta") },
                placeholder = { Text("Selecione o tipo de alerta") },
                modifier = Modifier.fillMaxWidth()
            )

            Column(modifier = Modifier.fillMaxWidth()) {

                Text("Criticidade do alerta", fontSize = 14.sp)

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 6.dp).fillMaxWidth()) {
                    listOf(
                        "leve" to Color(0xFFA4AC86),
                        "moderado" to Color(0xFF414833),
                        "crítico" to Color(0xFFA54738)
                    ).forEach {
                        val selected = it.first == criticality
                        Button(
                            onClick = { criticality = it.first },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selected) it.second else Color.Transparent,
                                contentColor = if (selected) Color.White else it.second
                            ),
                            border = ButtonDefaults.outlinedButtonBorder.takeIf { !selected },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(it.first, fontSize = 12.sp)
                        }
                    }
                }
            }

        // Local
        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Local") },
            placeholder = { Text("Adicione a localidade") },
            modifier = Modifier.fillMaxWidth()
        )


        OutlinedTextField(
            value = description,
            onValueChange = { if (it.length <= 300) description = it },
            label = { Text("Descrição - máx 300 caracteres") },
            placeholder = { Text("Descreva o que está acontecendo...") },
            modifier = Modifier.fillMaxWidth().weight(1f),
            maxLines = 5
        )
        Spacer(Modifier.height(4.dp))


        Button(
            onClick = onSend,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF414833)),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Enviar alerta", color = Color.White)
        }

        OutlinedButton(
            onClick = onCancel,
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Cancelar", color = Color(0xFF414833))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AlertFormScreenPreview() {
    AlertFormScreen(
        onSend = {},
        onCancel = {}
    )

}
