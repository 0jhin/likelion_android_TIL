//package com.example.myapplication0804
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxHeight
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import com.example.myapplication0804.ui.theme.MyApplication0804Theme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            MyApplication0804Theme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Row(
//                        horizontalArrangement = Arrangement.SpaceBetween,
//                        modifier =
//                            Modifier
//                                .padding(innerPadding)
//                                .background(Color.LightGray)
//                                .fillMaxSize()
//                    ) {
//                        BoxA(modifier = Modifier
//                            .background(Color.Red)
//                            .width(100.dp)
//                            .fillMaxHeight(1f)
//                        )
//                        Spacer(modifier = Modifier.padding(200.dp))
//                        Column (modifier = Modifier.padding(top = 10.dp)){
//                            BoxB(modifier = Modifier
//                                .background(Color.Cyan)
//                                .width(100.dp)
//                                .height(100.dp)
////                                .align(alignment = Alignment.Top)
////                            .padding(10.dp)
//
//                            )
//                        }
//                        BoxC(modifier = Modifier
//                            .background(Color.Green)
//                            .width(100.dp)
//                            .fillMaxHeight(1f)
//                        )
//
//                    }
////                    Column(
////                        verticalArrangement = Arrangement.SpaceBetween,
////                        horizontalAlignment = Alignment.Start,
////                        modifier = Modifier
////                        .fillMaxSize()
////                        .verticalScroll(rememberScrollState())
////                        .background(Color.LightGray)
////                        .padding(innerPadding)) {
////                        BoxA(modifier = Modifier
////                            .background(Color.Yellow)
////                            .fillMaxWidth(0.5f)
////                            .weight(0.5f)
////                        )
////                        BoxB(modifier = Modifier
////                            .background(Color.Cyan)
////                            .fillMaxWidth(1f)
////                            .height(50.dp)
////                            .weight(0.5f)
////                        )
////                        BoxC(modifier = Modifier
////                            .background(Color.Green)
////                            .fillMaxWidth(1f)
////                            .weight(1f)
////                        )
////                    }
////                    Box("yj", Modifier.padding(innerPadding))
////                    Greeting(
////                        name = "Android",
////                        modifier = Modifier
////                            .padding(innerPadding)
////                            .background(color = Color.Red)
////                            .padding(30.dp)
////                            .background(color = Color.Green)
////                            .padding(30.dp)
////                            .background(color = Color.Cyan)
////                            .padding(30.dp)
////                    )
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Composable
//fun Box(name: String = "1", modifier: Modifier = Modifier) {
//    Text(text = name,
//        modifier
//            .size(120.dp)
//            .background(color = Color.Yellow)
//    )
//}
//
//@Composable
//fun BoxA(name: String = "A", modifier: Modifier = Modifier) {
//    Text(text = name,
//        modifier
//    )
//}
//
//@Composable
//fun BoxB(name: String = "B", modifier: Modifier = Modifier) {
//    Text(text = name,
//        modifier
//    )
//}
//
//@Composable
//fun BoxC(name: String = "C", modifier: Modifier = Modifier) {
//    Text(text = name,
//        modifier
//    )
//}
//
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    MyApplication0804Theme {
//        Greeting("Android")
//    }
//}