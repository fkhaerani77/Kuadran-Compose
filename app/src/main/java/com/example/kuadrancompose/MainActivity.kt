package com.example.kuadrancompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kuadrancompose.ui.theme.KuadranComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KuadranComposeTheme {
                Surface (modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TextRow1(headline1 = stringResource(R.string.headline1),
                        fillHeadline1 = stringResource(R.string.fillHeadline1),
                        headline2 = stringResource(R.string.headline2),
                        fillHeadline2 = stringResource(R.string.fillHeadline2),
                        headline3 = stringResource(R.string.headline3),
                        fillHeadline3 = stringResource(R.string.fillHeadline3),
                        headline4 = stringResource(R.string.headline4),
                        fillHeadline4 = stringResource(R.string.fillHeadline4)
                    )
                }
            }
        }
    }
}

@Composable
fun TextRow1(headline1: String,
             fillHeadline1: String,
             headline2: String,
             fillHeadline2: String,
             headline3: String,
             fillHeadline3: String,
             headline4: String,
             fillHeadline4: String,
             modifier: Modifier = Modifier) {
    Column (modifier = Modifier.fillMaxSize()){
        Row(modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
        ) {
            Column(modifier = Modifier
                .weight(1F)
                .fillMaxSize()
                .background(Color(0xFFEADDFF))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = headline1,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = fillHeadline1,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
            Column(modifier = Modifier
                .weight(1F)
                .fillMaxSize()
                .background(Color(0xFFD0BCFF))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = headline2,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = fillHeadline2,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
        }
        Row(modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
        ) {
            Column(modifier = Modifier
                .weight(1F)
                .fillMaxSize()
                .background(Color(0xFFB69DF8))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = headline3,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = fillHeadline3,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
            Column(modifier = Modifier
                .weight(1F)
                .fillMaxSize()
                .background(Color(0xFFF6EDFF))
                .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = headline4,
                    fontWeight = FontWeight.Bold,
                    modifier = modifier
                )
                Text(
                    text = fillHeadline4,
                    textAlign = TextAlign.Justify,
                    modifier = modifier
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KuadranComposeTheme {
        TextRow1(headline1 = "Text composable", fillHeadline1 = "Displays text and follows the recommended Material Design guidelines.",  headline2 = "Image composable", fillHeadline2 = "Creates a composable that lays out and draws a given Painter class object.", headline3 = "Row composable", fillHeadline3 = "A layout composable that places its children in a horizontal sequence.", headline4 = "Column composable", fillHeadline4 = "A layout composable that places its children in a vertical sequence.")
    }
}