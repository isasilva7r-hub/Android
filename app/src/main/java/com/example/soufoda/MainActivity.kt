package com.example.soufoda

import android.os.Bundle
import android.content.SharedPreferences
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.soufoda.ui.theme.SouFodaTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("usuario", MODE_PRIVATE)

        setContent {
            SouFodaTheme {
                LoginScreen(this, prefs)
            }
        }
    }
}


@Composable
fun LoginScreen(
    activity: ComponentActivity,
    prefs: SharedPreferences
) {

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineLarge
        )


        Spacer(modifier = Modifier.height(30.dp))


        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(15.dp))


        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            label = { Text("Senha") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(modifier = Modifier.height(25.dp))


        // BOTÃO ENTRAR
        Button(
            onClick = {

                val emailSalvo = prefs.getString("email", "")
                val senhaSalva = prefs.getString("senha", "")


                if (email == emailSalvo && senha == senhaSalva) {

                    // Vai para tela inicial do celular
                    activity.moveTaskToBack(true)

                } else {

                    println("Email ou senha incorretos")

                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }


        Spacer(modifier = Modifier.height(10.dp))


        OutlinedButton(
            onClick = {

                prefs.edit()
                    .putString("email", email)
                    .putString("senha", senha)
                    .apply()


                email = ""
                senha = ""

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cadastrar")
        }

    }
}