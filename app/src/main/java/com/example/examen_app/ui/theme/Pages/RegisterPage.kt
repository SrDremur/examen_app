package com.example.examen_app.ui.theme.Pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen_app.ui.theme.Input
import com.example.examen_app.ui.theme.PrimaryButton

@Composable

fun RegisterPage(
    modifier: Modifier = Modifier,
    onOpenLoginClicked: () -> Unit
){
    var name by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var confirmar by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf(false) }
    var correoError by remember { mutableStateOf(false) }
    var contraseñaError by remember { mutableStateOf(false) }
    var confirmarError by remember { mutableStateOf(false) }

    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ){
        item {
            Text(
                text = "Create your account",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
            )
            Text(
                text = "Signup",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 75.dp)
                    .fillMaxWidth(),
            )
        }
        item {
            Input(
                value = name,
                onValueChange = {
                    name = it
                    if (nameError) nameError = false
                },
                errorMessage = "El nombre es requerido",
                label ="Name",
                isError = nameError
            )
        }
        item {
            Input(
                value = correo,
                onValueChange = {
                    correo = it
                    if (correoError) correoError = false
                },
                errorMessage = "El correo es requerido",
                label ="Email",
                isError = correoError
            )
        }
        item {
            Input(
                value = contraseña,
                onValueChange = {
                    contraseña = it
                    if (confirmarError) contraseñaError = false
                },
                errorMessage = "La contraseña es requerida",
                label ="Password",
                isError = contraseñaError
            )
        }
        item {
            Input(
                value = confirmar,
                onValueChange = {
                    confirmar = it
                    if (confirmar != contraseña) confirmarError = false
                },
                errorMessage = "La contraseña no coinside",
                label ="Confirm password",
                isError = confirmarError
            )
        }
        item {
            PrimaryButton(
                onClick = {},
                text = "SignUp",
                isNavigationArrowVisible = false,
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.Blue
                ),
                shadowColor = Color.Gray,
                cornerRadius = 8.dp
            )
        }
        item {
            Box (
                modifier = Modifier
            ){  }
        }
    }
}