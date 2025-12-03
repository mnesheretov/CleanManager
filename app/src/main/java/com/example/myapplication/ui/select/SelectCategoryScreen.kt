package com.example.myapplication.ui.select

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.BorderStroke

@Composable
fun SelectCategoryScreen(
    onCategorySelected: (String) -> Unit,
    onGoProClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            "Что очистить?",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        CategoryButton("Все сразу (PRO)", true) {
            onGoProClick()
        }

        CategoryButton("Фото — Бесплатно") {
            onCategorySelected("photo")
        }

        CategoryButton("Видео (PRO)", true) {
            onGoProClick()
        }

        CategoryButton("Мессенджеры — Бесплатно") {
            onCategorySelected("messengers")
        }
    }
}

@Composable
private fun CategoryButton(
    title: String,
    pro: Boolean = false,
    onClick: () -> Unit
) {
    val borderColor = if (pro) MaterialTheme.colorScheme.primary else Color.LightGray

    Card(
        border = BorderStroke(2.dp, borderColor),
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(title)
        }
    }
}
