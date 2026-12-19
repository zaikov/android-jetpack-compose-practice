package com.zaikov.module2_allpracticies

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

@Composable
fun Hello(name: String?) {
    Text(
        text = if (name != null) "Привет, $name!" else "Имя не задано",
        fontSize = 24.sp
    )
}