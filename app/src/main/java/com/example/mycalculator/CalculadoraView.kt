package com.example.mycalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculadoraView(viewModel: CalculadoraViewModel) {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {

        //PARTE INFERIOR: CALCULADORA COMPLETA
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))

            //PANTALLA
            Text(
                text = viewModel.pantalla,
                color = Color.White,
                fontSize = 80.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                maxLines = 1
            )

            //FILA 1 (AC, +/-, %, ÷)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BotonBase("AC", Color(0xFFA5A5A5), Color.Black, Modifier.weight(1f)) { viewModel.limpiarPantalla() }
                BotonBase("+/-", Color(0xFFA5A5A5), Color.Black, Modifier.weight(1f)) {}
                BotonBase("%", Color(0xFFA5A5A5), Color.Black, Modifier.weight(1f)) {}
                BotonBase("÷", Color(0xFFFF9F0A), Color.White, Modifier.weight(1f)) { viewModel.operacionPulsada("/") }
            }
            Spacer(modifier = Modifier.height(10.dp))

            //FILA 2 (7, 8, 9, ×)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BotonBase("7", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("7") }
                BotonBase("8", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("8") }
                BotonBase("9", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("9") }
                BotonBase("×", Color(0xFFFF9F0A), Color.White, Modifier.weight(1f)) { viewModel.operacionPulsada("*") }
            }
            Spacer(modifier = Modifier.height(10.dp))

            //FILA 3 (4, 5, 6, -)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BotonBase("4", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("4") }
                BotonBase("5", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("5") }
                BotonBase("6", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("6") }
                BotonBase("-", Color(0xFFFF9F0A), Color.White, Modifier.weight(1f)) { viewModel.operacionPulsada("-") }
            }
            Spacer(modifier = Modifier.height(10.dp))

            //FILA 4 (1, 2, 3, +)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BotonBase("1", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("1") }
                BotonBase("2", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("2") }
                BotonBase("3", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.numeroPulsado("3") }
                BotonBase("+", Color(0xFFFF9F0A), Color.White, Modifier.weight(1f)) { viewModel.operacionPulsada("+") }
            }
            Spacer(modifier = Modifier.height(10.dp))

            //FILA 5 (0, ., =)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BotonLargo("0", Color(0xFF333333), Modifier.weight(2.1f)) { viewModel.numeroPulsado("0") }
                BotonBase(".", Color(0xFF333333), Color.White, Modifier.weight(1f)) { viewModel.puntoPulsado() }
                BotonBase("=", Color(0xFFFF9F0A), Color.White, Modifier.weight(1f)) { viewModel.calcularResultado() }
            }
        }

        //SUPERIOR: BOTÓN E HISTORIAL
        Column(
            modifier = Modifier
                .padding(top = 40.dp, start = 16.dp)
                .align(Alignment.TopStart)
        ) {
            Button(
                onClick = { viewModel.toggleHistorial() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
            ) {
                Text(if (viewModel.mostrarHistorial) "Cerrar" else "Historial")
            }

            if (viewModel.mostrarHistorial) {
                Card(
                    modifier = Modifier.padding(top = 8.dp).width(250.dp).heightIn(max = 300.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
                ) {
                    LazyColumn(modifier = Modifier.padding(12.dp)) {
                        items(viewModel.historial) { operacion ->
                            Text(text = operacion, color = Color.LightGray, fontSize = 16.sp)
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BotonBase(texto: String, fondo: Color, textoCol: Color, modifier: Modifier, click: () -> Unit) {
    Button(onClick = click, modifier = modifier.aspectRatio(1f), shape = CircleShape, colors = ButtonDefaults.buttonColors(containerColor = fondo), contentPadding = PaddingValues(0.dp)) {
        Text(text = texto, fontSize = 30.sp, color = textoCol)
    }
}

@Composable
fun BotonLargo(texto: String, fondo: Color, modifier: Modifier, click: () -> Unit) {
    Button(onClick = click, modifier = modifier.height(80.dp), shape = CircleShape, colors = ButtonDefaults.buttonColors(containerColor = fondo)) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
            Text(text = texto, fontSize = 30.sp, color = Color.White, modifier = Modifier.padding(start = 24.dp))
        }
    }
}