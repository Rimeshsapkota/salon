package com.salon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.salon.ui.screens.LoginScreen
import com.salon.ui.theme.SalonTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            SalonTheme {

                LoginScreen(
                    onLoginClick = { email, password ->

                        println("Email: $email")
                        println("Password: $password")

                    }
                )

            }
        }
    }
}