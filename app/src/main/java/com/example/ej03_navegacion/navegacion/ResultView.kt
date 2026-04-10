package com.example.ej03_navegacion.navegacion

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ej03_navegacion.R
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ResultView(edad: Int) {

    var mensaje = ""
    var imagen = R.drawable.joven

    when {
        edad <= 14 -> {
            mensaje = "Menor de edad"
            imagen = R.drawable.nino
        }

        edad == 15 -> mensaje = "Mayor de edad en Indonesia pero no en México"
        edad == 16 -> mensaje = "Mayor de edad en Cuba pero no en México"
        edad == 17 -> mensaje = "Mayor de edad en Corea del Norte pero no en México"
        edad == 18 -> mensaje = "Mayor de edad en México y gran parte de Latinoamérica"
        edad == 19 -> mensaje = "Mayor de edad en Corea del Sur"
        edad == 20 -> mensaje = "Mayor de edad en Japón"
        edad == 21 -> mensaje = "Mayor de edad en USA y posiblemente en todo el mundo"

        edad >= 65 -> {
            mensaje = "Ya te puedes jubilar"
            imagen = R.drawable.viejito
        }

        edad >= 60 -> {
            mensaje = "Eres de la tercera edad"
            imagen = R.drawable.viejito
        }

        else -> mensaje = "Edad no contemplada"
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.padding(20.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Edad: $edad")

                Spacer(modifier = Modifier.height(10.dp))

                Text(mensaje)

                Spacer(modifier = Modifier.height(10.dp))

                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = "imagen",
                    modifier = Modifier.size(120.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ResultPreview() {
    ResultView(18)
}