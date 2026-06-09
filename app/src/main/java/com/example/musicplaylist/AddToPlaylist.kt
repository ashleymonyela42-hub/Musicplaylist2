package com.example.musicplaylist

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicplaylist.ui.theme.MusicplaylistTheme

class AddToPlaylist : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicplaylistTheme {
                Column() {
                    Text("Enter song details")
                    var songName by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = songName,
                        onValueChange = { songName = it },
                        label = { Text("Song Name") }
                    )
                    var artistName by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = artistName,
                        onValueChange = { artistName = it },
                        label = { Text("Artist Name") }
                    )
                    var rating by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = rating,
                        onValueChange = { rating = it },
                        label = { Text("Rating(1-5)") }
                    )
                    var comments by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = comments,
                        onValueChange = { comments = it },
                        label = { Text("Comments") }
                    )
                    Row() {
                        Button(
                            onClick = {
                            val intent = Intent(this@AddToPlaylist, MainActivity::class.java)
                                startActivity(intent)
                            }
                        ){
                            Text("Home")
                        }
                    }


                }
            }
        }
    }
}

