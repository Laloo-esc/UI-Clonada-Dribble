package com.example.holamundo.sevillacarrillo.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.holamundo.sevillacarrillo.R

@Composable
fun PantallPerfil() {
    var selectedAge by remember { mutableStateOf(5) }
    var selectedButton by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(12.dp)
    ) {
        Text(
            text = "Leones",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Serif,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(
                onClick = { selectedButton = 1 },
                modifier = Modifier
                    .size(width = 140.dp, height = 44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedButton == 1) Color(0xFF81C784) else Color(0xFF66BB6A),
                    contentColor = Color.White
                )
            ) {
                Text(text = "Macho", fontSize = 14.sp, fontFamily = FontFamily.SansSerif)
            }

            Spacer(modifier = Modifier.size(12.dp))
            Button(
                onClick = { selectedButton = 2 },
                modifier = Modifier
                    .size(width = 140.dp, height = 44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedButton == 2) Color(0xFFAED581) else Color(0xFF8BC34A),
                    contentColor = Color.White
                )
            ) {
                Text(text = "Hembra", fontSize = 14.sp, fontFamily = FontFamily.SansSerif)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.lala),
                contentDescription = "Imagen de perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(230.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AgeSelector(
                selectedAge = selectedAge,
                onAgeChange = { newAge -> selectedAge = newAge }
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { selectedButton = 3 },
                modifier = Modifier
                    .size(width = 160.dp, height = 44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedButton == 3) Color(0xFF66BB6A) else Color(0xFF2E7D32),
                    contentColor = Color.White
                )
            ) {
                Text("ENVIAR", fontSize = 14.sp, fontFamily = FontFamily.SansSerif)
            }
        }
    }
}

@Composable
fun AgeSelector(selectedAge: Int, onAgeChange: (Int) -> Unit) {
    val scrollState = rememberScrollState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .background(Color(0xFFDFF5E6), RoundedCornerShape(10.dp))
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Text(
                text = selectedAge.toString(),
                fontSize = 52.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(scrollState)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (age in 0..10) {
                val isSelected = age == selectedAge
                val chipBg = if (isSelected) Color(0xFF81C784) else Color(0xFFF1F8F2)
                val chipTextColor = if (isSelected) Color.White else Color(0xFF2E7D32)

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(chipBg)
                        .clickable {
                            onAgeChange(age)
                        }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = age.toString(),
                        color = chipTextColor,
                        fontSize = if (isSelected) 18.sp else 14.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontFamily = FontFamily.SansSerif
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallPerfilPreview() {
    PantallPerfil()
}
