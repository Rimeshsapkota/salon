package com.salon.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Salon Homes")
                }
            )
        }

    ) { padding ->


        Column(

            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.Center

        ) {


            Text(
                text = "Welcome to Salon App",
                style = MaterialTheme.typography.headlineMedium
            )


            Spacer(
                modifier = Modifier.height(20.dp)
            )


            Button(
                onClick = {

                }
            ) {

                Text("Book Appointment")

            }

        }

    }
}