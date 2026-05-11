package ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.vacaciones.FullImageActivity
import com.example.vacaciones.MapActivity
import com.example.vacaciones.VacationViewModel

@Composable
fun MainScreen(
    vacationViewModel: VacationViewModel = viewModel()
) {

    val context = LocalContext.current

    var titulo by remember { mutableStateOf("") }

    var descripcion by remember { mutableStateOf("") }

    val listaImagenes by vacationViewModel.images.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->

        uri?.let {

            vacationViewModel.addImage(it)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Vacaciones",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = {
                titulo = it
            },
            label = {
                Text("Título")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                descripcion = it
            },
            label = {
                Text("Descripción")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                launcher.launch("image/*")
            }
        ) {

            Text("Agregar Foto")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow {

            items(listaImagenes) { imagen ->

                Image(
                    painter = rememberAsyncImagePainter(imagen),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .padding(8.dp)
                        .clickable {

                            val intent = Intent(
                                context,
                                FullImageActivity::class.java
                            )

                            intent.putExtra(
                                "imageUri",
                                imagen.toString()
                            )

                            context.startActivity(intent)
                        }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val intent = Intent(
                    context,
                    MapActivity::class.java
                )

                intent.putExtra("titulo", titulo)

                intent.putExtra("descripcion", descripcion)

                context.startActivity(intent)
            }
        ) {

            Text("Ir al mapa")
        }
    }
}