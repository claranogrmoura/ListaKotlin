package com.example.testandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testandroid.ui.theme.TestAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAndroidTheme {
                Gatos()
            }
        }
    }
}

@Composable
fun Gatos() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Raças de Gatos",
            fontSize = 22.sp
        )

        val lista = listOf(
            "Siâmes",
            "Maine Coon",
            "Sphynx",
            "Persa",
            "Curto mericano",
            "Munchkin"
        )

        lista.forEach { item ->
            Text(
                text = "• $item",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
