package com.example.myapplication0804

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication0804.ui.theme.MyApplication0804Theme
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication0804Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)) {
                        Image(painter = painterResource(id = R.drawable.bookcover),
                            contentDescription = "책 표지",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(530.dp)
                        )
                        Text("지적 대화를 위한 넓고 얕은 지식 1", style = titleTextStyle,
                            modifier = Modifier
                                .fillMaxWidth(0.7f)
                                .fillMaxHeight(0.4f)
                        )
                        Row {
                            Text("10%", style = discountTextStyle,
                                modifier = Modifier
                                    .fillMaxHeight(0.4f)
                                    .width(70.dp)
                            )
                            Text("9,400", style = discountTextStyle,
                                modifier = Modifier
                                    .fillMaxWidth(0.7f)
                                    .fillMaxHeight(0.4f)
                                    .background(Color.Cyan.copy(0.3f))
                            )
                        }
                        Row(modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth()
                            .background(Color.Green)
                        ) {
                            Box(modifier = Modifier
                                .width(80.dp)
                                .height(80.dp)
                                .background(Color.Blue)
                            )
                            Box(modifier = Modifier
                                .width(100.dp)
                                .height(80.dp)
                                .background(Color.Yellow)
                            )
                            Box(modifier = Modifier
                                .height(80.dp)
                                .weight(1f)
                                .background(Color.Gray)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun BoxA(name: String = "A", modifier: Modifier = Modifier) {
    Text(text = name,
        modifier
    )
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplication0804Theme {
        Greeting("Android")
    }
}