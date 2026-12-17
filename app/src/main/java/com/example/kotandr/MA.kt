package com.example.kotandr

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import com.example.kotandr.ui.theme.KotAndrTheme

class MainActivity : ComponentActivity() {

    private val tag = "MainActivityLifecycle"

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate")

        setContent {
            val windowSize = calculateWindowSizeClass(this)

            KotAndrTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val mod = Modifier.padding(innerPadding)

                    // Раскомментируй нужный экран для проверки:
                    Task1Screen(modifier = mod)                               // Задание 1 + 2
                    // Task4CounterScreen(modifier = mod)                     // Задание 4
                    // Task5NavigationScreen(modifier = mod)                  // Задание 5
                    // Task6AdaptiveScreen(windowSize.widthSizeClass, mod)    // Задание 6
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy")
    }
}
