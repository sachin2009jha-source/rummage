package com.example.rummage

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rummage.ui.theme.RummageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RummageTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SearchBar(
                        modifier = Modifier
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SearchBar(modifier: Modifier = Modifier) {
    val query = rememberTextFieldState()
    val files = listOf("notes.pdf", "test.pdf", "scores.pdf", "games.pdf", "result.jpg")
    val matches: List<String> = files.filter { file -> file.contains(query.text, ignoreCase = true) }
    Column(modifier = modifier) {
        OutlinedTextField(
            placeholder = { Text("What are you looking for?") },
            state = query,
            modifier = modifier,
            lineLimits = TextFieldLineLimits.SingleLine,
            trailingIcon = {
                if(query.text.isNotEmpty()){
                    TextButton(
                        onClick = { query.clearText()}
                    ){ Text("Clear")}
                }
            }
        )
        if (query.text.isNotBlank()) {
            if (matches.isEmpty()) {
                Text("No files found!")
            } else {
                matches.forEach { file -> Text(
                    text = file,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 16.dp)
                        .clickable{
                            query.setTextAndPlaceCursorAtEnd(file)
                        }
                ) }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchBarPreview() {
    RummageTheme {
        SearchBar()
    }
}