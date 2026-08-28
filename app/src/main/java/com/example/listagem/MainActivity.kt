package com.example.listagem

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.test.espresso.base.Default
import com.example.listagem.ui.theme.ListagemTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListagemTheme {
                val listItems = rememberSaveable { mutableStateListOf<String>() }

                Column (
                    Modifier
                        .padding(top = 60.dp, start = 12.dp, end = 12.dp)
                ) {
                    Header()

                    Form(listItems = listItems)

                    List(listItems)
                }
            }
        }
    }
}

@Composable
fun Header(modifier: Modifier = Modifier){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.titleLarge
        )

        Menu()
    }
}

@Composable
fun Menu(modifier: Modifier = Modifier){
    val context = LocalContext.current

    var expanded by remember { mutableStateOf(false) }

    Box {
        TextButton(
            onClick = {
                expanded = true
            }
        ) {
            Image(
                painter = painterResource(R.drawable.menu),
                contentDescription = null
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {
            DropdownMenuItem(
                text = { Text("Configuração") },
                onClick = {
                    expanded = false
                    Toast.makeText(
                        context,
                        "Configuração acessada",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )

            DropdownMenuItem(
                text = { Text("Sobre") },
                onClick = {
                    expanded = false
                    Toast.makeText(
                        context,
                        "Sobre acessado.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }
    }
}

@Composable
fun Form(modifier: Modifier = Modifier, listItems: MutableList<String>){
    val context = LocalContext.current

    var textItem by remember { mutableStateOf("") }

    Column(modifier) {
        OutlinedTextField(
            value = textItem,
            onValueChange = { textItem = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.inversePrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 8.dp)
        ) {
            ElevatedButton(
                onClick = {
                    if(textItem != "") {
                        listItems.add(textItem)
                        textItem = ""
                    } else {
                        Toast.makeText(
                            context,
                            "Nenhum texto foi digitado.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            ) {
                Text("Adicionar");
            }
            ElevatedButton(
                onClick = {
                    if(!listItems.isEmpty()) {
                        listItems.removeAt(listItems.size - 1)
                    } else {
                        Toast.makeText(
                            context,
                            "Não há item para remover.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            ) {
                Text("Remover último");
            }
        }
    }

}

@Composable
fun List(
    items: List<String>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier) {
        items(items){item ->
            Item(item)
        }
    }
}

@Composable
fun Item(itemContent: String, modifier: Modifier = Modifier) {
    val expanded = remember { mutableStateOf(false) }
    Surface(
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier
            .padding(4.dp)
            .fillMaxWidth()
    ){
        Text(
            text = itemContent,
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun GreetingPreview() {
    ListagemTheme {
        Surface(
            Modifier.padding(8.dp)
        ) {
            List(listOf("Elemento 1", "Elemento 2", "Elemento 3"))
        }
    }
}