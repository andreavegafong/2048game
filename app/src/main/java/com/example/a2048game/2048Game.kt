package com.example.a2048game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview (showBackground = true)
@Composable

fun Pantallajuego(){
    Column(modifier = Modifier.fillMaxSize().background(color = Color(0xFFF5EDD5)), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Menu, contentDescription = "Flecha", modifier = Modifier.size(30.dp), tint = Color(0xFF442B05))
            Text("2048", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Color(0xFF645746))
            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Flecha", modifier = Modifier.size(30.dp), tint = Color(0xFF442B05))
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 17.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { }, modifier = Modifier.weight(2f), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCBBCA7), contentColor = Color.White), shape = RoundedCornerShape(12.dp)) {
                Text(text = "SCORE              1692", color = Color(0xFF8F7A66), fontWeight = FontWeight.Bold) }
            OutlinedButton(onClick = {}, modifier = Modifier.weight(2f), border = BorderStroke(2.dp, Color(0xFF8F7A66)), shape = RoundedCornerShape(12.dp)) {
                Text("BEST                7000", color = Color(0xFF8F7A66), fontWeight = FontWeight.Bold) }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Box(modifier = Modifier.size(350.dp).background(color = Color(0xFF918268), shape = RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
            Column(modifier = Modifier.padding(2.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { //el padding es para que los cuadritos no toquen la orilla cafe
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Celdas(numero = "4", colorFondo = Color(0xFFE7D49F), colorTexto = Color(0xFF4F3209))
                    Celdas(numero = "32", colorFondo = Color(0xFFF15E52), colorTexto = Color.White)
                    Celdas(numero = "8", colorFondo = Color(0xFFFDB344), colorTexto = Color.White)
                    Celdas(numero = "32", colorFondo = Color(0xFFF15E52), colorTexto = Color.White)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { Box(modifier = Modifier.size(77.dp).background(color = Color(0xFFA2907F), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {}
                    Celdas(numero = "16", colorFondo = Color(0xFFFD774E), colorTexto = Color.White)
                    Celdas(numero = "64", colorFondo = Color(0xFFF6473B), colorTexto = Color.White)
                    Celdas(numero = "4", colorFondo = Color(0xFFE7D49F), colorTexto = Color(0xFF4F3209))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.size(77.dp).background(color = Color(0xFFA2907F), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {}
                    Celdas(numero = "2", colorFondo = Color(0xFFEFDFC0), colorTexto = Color(0xFF4F3209))
                    Celdas(numero = "128", colorFondo = Color(0xFFECC03B), colorTexto = Color.White)
                    Celdas(numero = "64", colorFondo = Color(0xFFF6473B), colorTexto = Color.White)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(modifier = Modifier.size(77.dp).background(color = Color(0xFFA2907F), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {}
                    Box(modifier = Modifier.size(77.dp).background(color = Color(0xFFA2907F), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {}
                    Celdas(numero = "8", colorFondo = Color(0xFFFDB344), colorTexto = Color.White)
                    Box(modifier = Modifier.size(77.dp).background(color = Color(0xFFA2907F), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {}
                }

            }
        }
        Spacer(modifier = Modifier.height(20.dp))
                    Box(modifier = Modifier.height(90.dp).width(230.dp).background(color = Color(
                        0xFFE5D3C7
                    ),RoundedCornerShape(25.dp)).padding(12.dp), contentAlignment = Alignment.Center)
                    {   Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceEvenly) {
                        Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp))
                        {
                            Box(modifier = Modifier.size(48.dp).background(color = Color(0xFFC5B6AB),shape = RoundedCornerShape(12.dp)),contentAlignment = Alignment.Center){
                                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Flecha", modifier = Modifier.size(30.dp), tint = Color.White)
                            }
                        }
                        Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp))
                        {
                            Box(modifier = Modifier.size(48.dp).background(color = Color(0xFFC5B6AB),shape = RoundedCornerShape(12.dp)),contentAlignment = Alignment.Center){
                                Icon(imageVector = Icons.Default.AddCircle, contentDescription = "Flecha", modifier = Modifier.size(30.dp), tint = Color.White)
                            }
                        }
                        Column(modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp))
                        {
                            Box(modifier = Modifier.size(48.dp).background(color = Color(0xFFEADED8),shape = RoundedCornerShape(12.dp)),contentAlignment = Alignment.Center){
                                Icon(imageVector = Icons.Default.ExitToApp, contentDescription = "Flecha", modifier = Modifier.size(30.dp), tint = Color.White)
                            }
                        }
                    }
                    }

        }
    }




@Composable
fun Celdas(numero: String,colorFondo: Color,colorTexto: Color){
    Box(modifier = Modifier.size(77.dp).background(color = colorFondo, shape = RoundedCornerShape(8.dp)),contentAlignment = Alignment.Center){
        Text(numero, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = colorTexto)
    }

}