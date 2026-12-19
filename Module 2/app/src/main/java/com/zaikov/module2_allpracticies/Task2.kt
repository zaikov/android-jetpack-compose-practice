package com.zaikov.module2_allpracticies

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "portrait",
    showSystemUi = true,
    device = "spec:width=360dp,height=800dp,dpi=420"
)

@Preview(
    name = "landscape",
    showSystemUi = true,
    device = "spec:width=800dp,height=360dp,dpi=420"
)

@Preview(
    name = "round",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,dpi=320,isRound=true"
)

@Composable
fun HelloPreview(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    )
    {
        Hello("Влад")
    }
}