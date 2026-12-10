package com.aulasandroid.exercicio02_contador_idade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.exercicio02_contador_idade.ui.theme.Exercicio02_contador_idadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Exercicio02_contador_idadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AgeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AgeScreen(modifier: Modifier = Modifier){
    var contadorIdade by remember {
        mutableStateOf(0)
    }

    Column(
        modifier
            .fillMaxSize()
            .background(Color.Cyan),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Qual é a sua idade?",
            color = Color.Blue,
            fontSize = 25.sp,
            modifier = Modifier
                .padding(12.dp)
        )

        Text(
            text = "Aperte os botões para informar a sua idade",
            fontSize = 18.sp
        )

        Text(
            text = "$contadorIdade",
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            modifier = Modifier
                .padding(15.dp)
        )

        Row() {
            Button(
                onClick = {
                    if (contadorIdade > 0){
                        contadorIdade--
                    }
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                modifier = Modifier
                    .size(60.dp)
            ) {
                Text("-", fontSize = 30.sp)
            }

            Spacer(modifier = Modifier.size(20.dp))

            Button(
                onClick = {
                    if (contadorIdade < 180){
                        contadorIdade++
                    }
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue
                ),
                modifier = Modifier
                    .size(60.dp)
            ) {
                Text("+", fontSize = 30.sp)
            }
        }

        Text(
            text = "Você é ${
                if (contadorIdade >= 18) "MAIOR" else "MENOR"
            } de idade",
            color = Color.Blue,
            fontSize = 23.sp,
            modifier = Modifier
                .padding(20.dp)
        )
    }
}