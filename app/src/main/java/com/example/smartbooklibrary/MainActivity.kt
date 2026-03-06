package com.example.smartbooklibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Book(
    val title: String,
    val author: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SmartBookApp()
        }
    }
}

@Composable
fun SmartBookApp() {

    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }

    var books by remember { mutableStateOf(listOf<Book>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "SmartBook Library",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Book Title") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Author Name") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            if (title.isNotEmpty() && author.isNotEmpty()) {
                books = books + Book(title, author)
                title = ""
                author = ""
            }
        }) {
            Text("Add Book")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(books) { book ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {
                            Text(text = "Title: ${book.title}")
                            Text(text = "Author: ${book.author}")
                        }

                        Button(onClick = {
                            books = books - book
                        }) {
                            Text("Remove")
                        }
                    }
                }
            }
        }
    }
}