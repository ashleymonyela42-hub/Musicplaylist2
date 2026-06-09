package com.example.musicplaylist

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.musicplaylist.ui.theme.MusicplaylistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusicplaylistTheme {
                Column() {
                Text("Hello, welcome to Music Playlist")
                    Button(
                        onClick = {
                            val intent = Intent(this@MainActivity, AddToPlaylist::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Add to playlist")
                    }
                    Button(
                        onClick = {
                            val intent = Intent(this@MainActivity, DetailedView::class.java)
                            startActivity(intent)
                        }
                    ) {
                        Text("Detailed view")
                    }
                    Button(
                        onClick = {
                            finishAffinity()
                        }
                    ) {
                        Text("Exit")
                    }
                }

            }

        }
    }
}


