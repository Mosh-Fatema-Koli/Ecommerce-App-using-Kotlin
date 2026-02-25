 package com.ecommarrce_app
import AppNavGraph
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.core.theme.MyApplicationTheme


 class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme { // Material3 theme
                val navController = rememberNavController() // navigation controller
                AppNavGraph(navController) // calls your navigation graph
            }
        }
    }
}
