package com.infinitylinks.app.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.app.R
import com.infinitylinks.app.R

data class Product(val name: String, val imageRes: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(navController: NavController) {
    val context = LocalContext.current
    var darkTheme by remember { mutableStateOf(false) }
    val cartItems = remember { mutableStateListOf<Product>() }

    val products = listOf(
        Product("Silver Watch", R.drawable.watch1),
        Product("Black Bracelet", R.drawable.watch2),
        Product("Touch-screen Watch", R.drawable.watch3)
    )

    MaterialTheme(colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Shop") },
                    actions = {
                        IconButton(onClick = { darkTheme = !darkTheme }) {
                            Icon(
                                imageVector = if (darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                contentDescription = "Toggle Theme"
                            )
                        }
                    }
                )
            },
            bottomBar = {
                if (cartItems.isNotEmpty()) {
                    BottomAppBar {
                        Button(
                            onClick = {
                                val message = buildString {
                                    append("Hi Infinity Links, I'd like to order:\n")
                                    cartItems.forEachIndexed { index, product ->
                                        append("${index + 1}. ${product.name}\n")
                                    }
                                }
                                val intent = Intent(Intent.ACTION_VIEW).apply {
                                    data = Uri.parse(
                                        "https://wa.me/254768810610?text=${Uri.encode(message)}"
                                    )
                                }
                                context.startActivity(intent)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Text("Order ${cartItems.size} item(s)")
                        }
                    }
                }
            }
        ) { innerPadding ->
            LazyColumn(
                contentPadding = innerPadding,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                items(products) { product ->
                    val isInCart = product in cartItems

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (isInCart) cartItems.remove(product) else cartItems.add(product)
                            }
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = product.imageRes),
                                contentDescription = product.name,
                                modifier = Modifier.size(100.dp),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    product.name,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = if (isInCart) "Tap to remove from cart" else "Tap to add to cart",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isInCart) Color.Red else Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
