package com.example.amphibians

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.amphibians.model.Amphibian
import com.example.amphibians.model.MainViewModel
import com.example.amphibians.ui.theme.AmphibiansTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            AmphibiansTheme {
                Amphibians(viewModel)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = {
            Text(
                text = "Amphibians"
            )
        }
    )
}


@Composable
fun Amphibians(viewModel: MainViewModel = viewModel()) {
    // This triggers the fetch once when the Composable first enters the tree
    LaunchedEffect(Unit) {
        viewModel.fetchItems()
    }

    Column {
        TopBar()
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            // Use the observable list directly from the ViewModel
            items(viewModel.items.size) { index ->
                Amphibian(viewModel.items[index])
            }
        }
    }
}


@Composable
fun Amphibian(amphibian: Amphibian) {
    Column(
        modifier = Modifier.padding(16.dp)
            .background(MaterialTheme.colorScheme.primaryContainer),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${amphibian.name} (${amphibian.type})",
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(amphibian.imgSrc)
                .crossfade(true)
                .build(),
            placeholder = painterResource(R.drawable.placeholder),
            contentDescription = amphibian.name,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = amphibian.desc,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun AmphibiansPreview() {
    val viewModel: MainViewModel = viewModel()
    AmphibiansTheme {
        Amphibians(viewModel)
    }
}