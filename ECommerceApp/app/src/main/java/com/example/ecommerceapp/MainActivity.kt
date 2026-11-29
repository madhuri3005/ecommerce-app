
package com.example.ecommerceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val rating: Double
)

private val sampleProducts = listOf(
    Product(1, "Wireless Headphones", "Electronics", 1999.0, 4.8),
    Product(2, "Minimalist Watch", "Accessories", 1499.0, 4.6),
    Product(3, "Running Sneakers", "Fashion", 2299.0, 4.7),
    Product(4, "Pour-Over Coffee Set", "Home", 899.0, 4.5),
    Product(5, "Mechanical Keyboard", "Electronics", 3499.0, 4.9)
)

private val categories = listOf("All", "Electronics", "Fashion", "Home", "Accessories")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StorefrontScreen()
            }
        }
    }
}

@Composable
fun StorefrontScreen() {
    var selectedCategory by remember { mutableStateOf("All") }
    var cartCount by remember { mutableIntStateOf(0) }

    val filteredProducts = remember(selectedCategory) {
        if (selectedCategory == "All") sampleProducts
        else sampleProducts.filter { it.category == selectedCategory }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ShopAura", fontWeight = FontWeight.Bold) },
                actions = {
                    Text(
                        text = "Cart ($cartCount)",
                        modifier = Modifier.padding(end = 16.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) }
                    )
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredProducts, key = { it.id }) { product ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = product.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "${product.category} • ★ ${product.rating}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "₹${product.price.toInt()}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Button(onClick = { cartCount++ }) {
                                Text("Add")
                            }
                        }
                    }
                }
            }
        }
    }
}