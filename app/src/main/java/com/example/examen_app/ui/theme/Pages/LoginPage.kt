package com.example.examen_app.ui.theme.Pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
fun LoginPage(
    modifier: Modifier = Modifier,
    onOpenRegisterClicked: () -> Unit
){
    var correo by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }

    var correoError by remember { mutableStateOf(false) }
    var contraseñaError by remember { mutableStateOf(false) }

    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp)
    ){
        item {
            Text(
                text = "Login",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .padding(horizontal = 130.dp)
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
            )
            Text(
                text = "Welcome back!",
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
                    if (contraseñaError) contraseñaError = false
                },
                errorMessage = "La contraseña es requerida",
                label ="Password",
                isError = contraseñaError
            )
        }
        item {
            Text(
                text = "Forgot Password?",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                modifier = Modifier
                    .padding(horizontal = 95.dp)
                    .fillMaxWidth(),
            )
        }
        item {
            PrimaryButton(
                onClick = {
                    if(contraseña.isBlank()){contraseñaError = true}
                    if (correo.isBlank()){correoError = true}
                },
                text = "SignUp",
                isNavigationArrowVisible = false,
                modifier=Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.Blue
                ),
                shadowColor = Color.Gray,
                cornerRadius = 8.dp
            )
        }
        item {
            PrimaryButton(
                onClick = onOpenRegisterClicked,
                text = "Don't have an acount? SignIn",
                isNavigationArrowVisible = false,
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.White
                ),
                shadowColor = Color.Gray,
                cornerRadius = 8.dp
            )
        }
        item {

        }
    }
}