package com.example.corrutinesapp_2026_ii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.corrutinesapp_2026_ii.MainViewModel.MainViewModel
import com.example.corrutinesapp_2026_ii.ui.CourutinesApp
import com.example.corrutinesapp_2026_ii.ui.theme.CorrutinesApp2026IITheme

class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CorrutinesApp2026IITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CourutinesApp(
                        mainVM = mainViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}