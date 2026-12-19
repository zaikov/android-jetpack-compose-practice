package com.zaikov.module2_allpracticies

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

//вариант 1
@Preview(showBackground = true, widthDp = 360)
@Composable
fun Contact1(){
    Column(
        modifier = Modifier.fillMaxWidth()
    ){
        Text("Имя: Евгений")
        Text("Отчество: Андреевич")
        Text("Фамилия: Лукашин")
        Text("Мобильный телефон: +7 495 495 95 95")
        Text("Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12")
    }
}

//вариант 2
@Composable
fun ContactCard(
    name: String,
    patronymic: String,
    surname: String,
    phone: String,
    address: String
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Имя: $name")
        Text("Отчество: $patronymic")
        Text("Фамилия: $surname")
        Text("Мобильный телефон: $phone")
        Text("Адрес: $address")
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun Contact2(){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ){
        ContactCard(
            "Евгений",
            "Андреевич",
            "Лукашин",
            "+7 495 495 95 95",
            "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
        )

        ContactCard(
            "Василий",
            "Егорович",
            "Кузякин",
            "-",
            "Ивановская область, дер. Крутово, д. 4"
        )

        ContactCard(
            "Людмила",
            "Прокофьевна",
            "Калугина",
            "+7 495 788 78 78",
            "Москва, Большая Никитская, д. 43, кв. 290"
        )
    }
}

//вариант 3
@Preview(showBackground = true, widthDp = 360)
@Composable
fun Contact3(){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Имя: Евгений")
            Text("Отчество: Андреевич")
            Text("Фамилия: Лукашин")
            Text("Мобильный телефон: +7 495 495 95 95")
            Text("Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12")
        }

        Image(
            painter = painterResource(android.R.drawable.btn_star_big_on),
            contentDescription = "Избранное",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun Task7(){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Contact1()
        Contact2()
        Contact3()
    }
}