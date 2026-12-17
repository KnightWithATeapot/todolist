package com.example.kotandr

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Task6AdaptiveScreen(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            // Одна колонка (телефон)
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(text = "Режим: Compact (1 колонка)")
                Text(text = "Список элементов")
                Text(text = "Детали выбранного элемента")
            }
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // Две колонки (планшет / широкий экран)
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Левая колонка: Список")
                    Text(text = "Элемент 1")
                    Text(text = "Элемент 2")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Правая колонка: Детали")
                    Text(text = "Подробное описание элемента")
                }
            }
        }
    }
}