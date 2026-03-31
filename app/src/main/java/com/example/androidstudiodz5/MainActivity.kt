package com.example.androidstudiodz5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}
@Composable
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TitleBlock()
        ColorRow()
        NestedContainer()
    }
}
@Composable
fun TitleBlock() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Пример Compose-приложения",
            fontSize = 16.sp,
            color = Color(0xFF000000)
        )
        Text(
            text = "Row, Column, Size, ARGB",
            fontSize = 16.sp,
            color = Color(0xFF666666)
        )
    }
}
@Composable
fun ColorRow() {
    Row(
        modifier = Modifier.padding(32.dp)
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFFF0000))
        )
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF00FF00))
        )
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xDF0066FF))
        )
    }
}

@Composable
fun NestedContainer() {
    Row(
        modifier = Modifier
            .padding(16.dp)
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Левая колонка",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF000000)
            )
            Text(
                text = "Текст 1",
                color = Color(0xFF666666)
            )
        }
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Правая колонка",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF000000)
            )
            Text(
                text = "Текст 2",
                color = Color(0xFF666666)
            )
        }
    }
}