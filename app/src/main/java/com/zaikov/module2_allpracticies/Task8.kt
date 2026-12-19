package com.zaikov.module2_allpracticies

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun WaterTracker(){
    var waterCount by rememberSaveable { mutableStateOf(0) }
    var daysCount by rememberSaveable { mutableStateOf(0) }

    val primaryColor = Color(0xFF1976D2)
    val secondaryColor = Color(0xFF039BE5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                waterCount += 250
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor
            )
        ){
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if(waterCount >= 1500){
                    daysCount++
                } else{
                    daysCount = 0
                }
                waterCount = 0
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor
            )
        ){
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Дней подряд: $daysCount",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}