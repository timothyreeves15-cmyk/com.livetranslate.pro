
package com.livetranslate.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.*
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var text by remember { mutableStateOf("Tap to Speak") }

            Scaffold {
                Column {
                    Button(onClick = {
                        text = "Listening... (hook speech here)"
                    }) {
                        Text(text)
                    }
                }
            }
        }
    }
}
