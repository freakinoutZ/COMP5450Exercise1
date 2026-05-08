package com.example.comp5450exercise1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.border
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.draw.alpha
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.text.input.PasswordVisualTransformation
data class Category(
    val name: String,
    @DrawableRes val imageRes: Int
)

data class ShopItem(
    val name: String,
    val category: String,
    val price: Double,
    val description: String,
    val sizes: List<String>,
    val colors: List<String>,
    @DrawableRes val imageRes: Int
)

data class BagItem(
    val item: ShopItem,
    val selectedSize: String,
    val selectedColor: String
)

sealed class Screen {
    object Login : Screen()
    object MainPage : Screen()
    object ShoppingBag : Screen()
    object Account : Screen()
    data class CategoryPage(val categoryName: String) : Screen()
    data class ItemDetail(val item: ShopItem) : Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SportsShopApp()
        }
    }
}

@Composable
fun SportsShopApp() {
    var currentScreen by remember {
        mutableStateOf<Screen>(Screen.Login)
    }

    var loggedInUsername by remember {
        mutableStateOf("")
    }

    val shoppingBag = remember {
        mutableStateListOf<BagItem>()
    }

    val categories = listOf(
        Category("Football", R.drawable.football),
        Category("Basketball", R.drawable.basketball),
        Category("Running Shoes", R.drawable.running_shoes),
        Category("Tennis Racket", R.drawable.tennis_racket),
        Category("Yoga Mat", R.drawable.yoga_mat),
        Category("Gym Bag", R.drawable.gym_bag)
    )

    val items = listOf(
        ShopItem(
            name = "Football 1",
            category = "Football",
            price = 24.99,
            description = "A standard football suitable for casual training and school sports.",
            sizes = listOf("Size 4", "Size 5"),
            colors = listOf("White", "Black", "Blue"),
            imageRes = R.drawable.football
        ),
        ShopItem(
            name = "Football 2",
            category = "Football",
            price = 34.99,
            description = "A stronger football with better grip and improved durability.",
            sizes = listOf("Size 4", "Size 5"),
            colors = listOf("Red", "White", "Green"),
            imageRes = R.drawable.football
        ),
        ShopItem(
            name = "Premium Football",
            category = "Football",
            price = 59.99,
            description = "A premium match-quality football designed for serious players.",
            sizes = listOf("Size 5"),
            colors = listOf("Gold", "Black", "White"),
            imageRes = R.drawable.football
        ),

        ShopItem(
            name = "Basketball 1",
            category = "Basketball",
            price = 29.99,
            description = "A basic basketball for indoor and outdoor practice.",
            sizes = listOf("Size 6", "Size 7"),
            colors = listOf("Orange", "Black"),
            imageRes = R.drawable.basketball
        ),
        ShopItem(
            name = "Street Basketball",
            category = "Basketball",
            price = 39.99,
            description = "A tough basketball made for outdoor courts and street games.",
            sizes = listOf("Size 7"),
            colors = listOf("Orange", "Blue", "Red"),
            imageRes = R.drawable.basketball
        ),
        ShopItem(
            name = "Premium Basketball",
            category = "Basketball",
            price = 69.99,
            description = "A high-quality basketball with soft touch and better control.",
            sizes = listOf("Size 6", "Size 7"),
            colors = listOf("Brown", "Black"),
            imageRes = R.drawable.basketball
        ),

        ShopItem(
            name = "Running Shoes 1",
            category = "Running Shoes",
            price = 79.99,
            description = "Light running shoes for daily jogging and casual workouts.",
            sizes = listOf("7", "8", "9", "10", "11"),
            colors = listOf("White", "Black", "Blue"),
            imageRes = R.drawable.running_shoes
        ),
        ShopItem(
            name = "Running Shoes 2",
            category = "Running Shoes",
            price = 99.99,
            description = "Comfortable running shoes with extra ankle support.",
            sizes = listOf("7", "8", "9", "10", "11"),
            colors = listOf("Black", "Red", "Grey"),
            imageRes = R.drawable.running_shoes
        ),
        ShopItem(
            name = "Premium Running Shoes",
            category = "Running Shoes",
            price = 139.99,
            description = "Premium running shoes designed for long-distance running.",
            sizes = listOf("8", "9", "10", "11", "12"),
            colors = listOf("White", "Green", "Black"),
            imageRes = R.drawable.running_shoes
        ),

        ShopItem(
            name = "Tennis Racket 1",
            category = "Tennis Racket",
            price = 49.99,
            description = "A beginner-friendly tennis racket with a balanced frame.",
            sizes = listOf("Small Grip", "Medium Grip"),
            colors = listOf("Blue", "Black"),
            imageRes = R.drawable.tennis_racket
        ),
        ShopItem(
            name = "Power Tennis Racket",
            category = "Tennis Racket",
            price = 79.99,
            description = "A racket designed for stronger shots and better control.",
            sizes = listOf("Medium Grip", "Large Grip"),
            colors = listOf("Red", "Black", "White"),
            imageRes = R.drawable.tennis_racket
        ),
        ShopItem(
            name = "Premium Tennis Racket",
            category = "Tennis Racket",
            price = 119.99,
            description = "A lightweight premium racket for advanced players.",
            sizes = listOf("Medium Grip", "Large Grip"),
            colors = listOf("Gold", "Black"),
            imageRes = R.drawable.tennis_racket
        ),

        ShopItem(
            name = "Yoga Mat 1",
            category = "Yoga Mat",
            price = 19.99,
            description = "A simple yoga mat for stretching and daily exercise.",
            sizes = listOf("Standard"),
            colors = listOf("Purple", "Blue", "Pink"),
            imageRes = R.drawable.yoga_mat
        ),
        ShopItem(
            name = "Thick Yoga Mat",
            category = "Yoga Mat",
            price = 29.99,
            description = "A thicker mat with extra comfort for floor workouts.",
            sizes = listOf("Standard", "Large"),
            colors = listOf("Green", "Black", "Purple"),
            imageRes = R.drawable.yoga_mat
        ),
        ShopItem(
            name = "Premium Yoga Mat",
            category = "Yoga Mat",
            price = 44.99,
            description = "A premium anti-slip yoga mat for serious training.",
            sizes = listOf("Large"),
            colors = listOf("Black", "Grey", "Blue"),
            imageRes = R.drawable.yoga_mat
        ),

        ShopItem(
            name = "Gym Bag 1",
            category = "Gym Bag",
            price = 39.99,
            description = "A basic sports bag for gym clothes and small equipment.",
            sizes = listOf("Small", "Medium"),
            colors = listOf("Black", "Blue"),
            imageRes = R.drawable.gym_bag
        ),
        ShopItem(
            name = "Training Gym Bag",
            category = "Gym Bag",
            price = 54.99,
            description = "A larger gym bag with more space for sports gear.",
            sizes = listOf("Medium", "Large"),
            colors = listOf("Black", "Red", "Grey"),
            imageRes = R.drawable.gym_bag
        ),
        ShopItem(
            name = "Premium Gym Bag",
            category = "Gym Bag",
            price = 79.99,
            description = "A premium gym bag with stronger material and larger capacity.",
            sizes = listOf("Large"),
            colors = listOf("Black", "Brown"),
            imageRes = R.drawable.gym_bag
        )
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.sports_background),
            contentDescription = "Sports shop background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xDD07111F),
                            Color(0xCC10243A),
                            Color(0xEEF3F4F6)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            if (currentScreen is Screen.Login) {
                LoginPage(
                    onLoginClick = { username ->
                        loggedInUsername = username
                        currentScreen = Screen.MainPage
                    }
                )
            } else {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    when (val screen = currentScreen) {
                        is Screen.MainPage -> {
                            MainPage(
                                categories = categories,
                                onCategoryClick = { category ->
                                    currentScreen = Screen.CategoryPage(category.name)
                                }
                            )
                        }

                        is Screen.CategoryPage -> {
                            CategoryPage(
                                categoryName = screen.categoryName,
                                items = items.filter { it.category == screen.categoryName },
                                onItemClick = { item ->
                                    currentScreen = Screen.ItemDetail(item)
                                },
                                onBackClick = {
                                    currentScreen = Screen.MainPage
                                }
                            )
                        }

                        is Screen.ItemDetail -> {
                            ItemDetailPage(
                                item = screen.item,
                                onAddToBag = { bagItem ->
                                    shoppingBag.add(bagItem)
                                    currentScreen = Screen.ShoppingBag
                                },
                                onBackClick = {
                                    currentScreen = Screen.CategoryPage(screen.item.category)
                                }
                            )
                        }

                        is Screen.ShoppingBag -> {
                            ShoppingBagPage(
                                shoppingBag = shoppingBag,
                                onRemoveItem = { bagItem ->
                                    shoppingBag.remove(bagItem)
                                },
                                onClearBag = {
                                    shoppingBag.clear()
                                }
                            )
                        }

                        is Screen.Account -> {
                            AccountPage(
                                username = loggedInUsername,
                                bagCount = shoppingBag.size,
                                onLogoutClick = {
                                    shoppingBag.clear()
                                    loggedInUsername = ""
                                    currentScreen = Screen.Login
                                }
                            )
                        }

                        is Screen.Login -> {
                            // Already handled above
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                BottomNavigationBar(
                    currentScreen = currentScreen,
                    bagCount = shoppingBag.size,
                    onMainPageClick = {
                        currentScreen = Screen.MainPage
                    },
                    onShoppingBagClick = {
                        currentScreen = Screen.ShoppingBag
                    },
                    onAccountClick = {
                        currentScreen = Screen.Account
                    }
                )
            }
        }
    }
}

@Composable
fun NavigationButtons(
    onMainPageClick: () -> Unit,
    onShoppingBagClick: () -> Unit,
    bagCount: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xCCFFFFFF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onMainPageClick,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFF0B1F33))
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Main Page",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Text(
                text = "SPORT GEAR",
                color = Color(0xFF0B1F33),
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Box {
                IconButton(
                    onClick = onShoppingBagClick,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFFFF6B35))
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Shopping Bag",
                        tint = Color.White,
                        modifier = Modifier.size(27.dp)
                    )
                }

                if (bagCount > 0) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(Color(0xFF00A896))
                            .border(
                                width = 2.dp,
                                color = Color.White,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = bagCount.toString(),
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoginPage(
    onLoginClick: (String) -> Unit
) {
    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(34.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xE60B1F33)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 14.dp)
        ) {
            Column(
                modifier = Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "SPORT GEAR",
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Login to continue shopping",
                    color = Color(0xFFE8EEF7),
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(28.dp))

                OutlinedTextField(
                    value = username,
                    onValueChange = {
                        username = it
                    },
                    label = {
                        Text("Username")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFFF6B35),
                        unfocusedBorderColor = Color(0xFFE8EEF7),
                        focusedLabelColor = Color(0xFFFF6B35),
                        unfocusedLabelColor = Color(0xFFE8EEF7),
                        cursorColor = Color(0xFFFF6B35)
                    )
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                    },
                    label = {
                        Text("Password")
                    },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color(0xFFFF6B35),
                        unfocusedBorderColor = Color(0xFFE8EEF7),
                        focusedLabelColor = Color(0xFFFF6B35),
                        unfocusedLabelColor = Color(0xFFE8EEF7),
                        cursorColor = Color(0xFFFF6B35)
                    )
                )

                Spacer(modifier = Modifier.height(26.dp))

                Button(
                    onClick = {
                        val finalUsername = username.ifBlank {
                            "Guest User"
                        }

                        onLoginClick(finalUsername)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6B35),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Login",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Demo login only. Password is not verified.",
                    color = Color.White.copy(alpha = 0.65f),
                    fontSize = 12.sp
                )
            }
        }
    }
}
@Composable
fun MainPage(
    categories: List<Category>,
    onCategoryClick: (Category) -> Unit
) {
    Column {
        HeaderCard(
            title = "SPORTS SHOP",
            subtitle = "Choose a category to explore sports gear"
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Categories",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(categories) { category ->
                CategoryCard(
                    category = category,
                    onClick = {
                        onCategoryClick(category)
                    }
                )
            }
        }
    }
}

@Composable
fun AccountPage(
    username: String,
    bagCount: Int,
    onLogoutClick: () -> Unit
) {
    Column {
        HeaderCard(
            title = "Account",
            subtitle = "View your shopping profile"
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xDD0B1F33)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "User Account",
                    tint = Color(0xFFFF6B35),
                    modifier = Modifier.size(90.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = username.ifBlank { "Guest User" },
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "Sports Shop Member",
                    color = Color(0xFFE8EEF7),
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                AccountInfoRow(
                    title = "Account Type",
                    value = "Demo User"
                )

                AccountInfoRow(
                    title = "Saved Items",
                    value = "$bagCount item(s) in bag"
                )

                AccountInfoRow(
                    title = "Login Mode",
                    value = "Frontend Only"
                )

                AccountInfoRow(
                    title = "Password Check",
                    value = "Not Required"
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onLogoutClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF6B35),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Logout",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
@Composable
fun CategoryPage(
    categoryName: String,
    items: List<ShopItem>,
    onItemClick: (ShopItem) -> Unit,
    onBackClick: () -> Unit
) {
    Column {
        Button(
            onClick = onBackClick,
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color(0xFF101820)
            )
        ) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(12.dp))

        HeaderCard(
            title = categoryName,
            subtitle = "Choose an item to see details"
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(items) { item ->
                ShopItemCard(
                    item = item,
                    onClick = {
                        onItemClick(item)
                    }
                )
            }
        }
    }
}

@Composable
fun ItemDetailPage(
    item: ShopItem,
    onAddToBag: (BagItem) -> Unit,
    onBackClick: () -> Unit
) {
    var selectedSize by remember(item.name) {
        mutableStateOf(item.sizes.first())
    }

    var selectedColor by remember(item.name) {
        mutableStateOf(item.colors.first())
    }

    LazyColumn {
        item {
            Button(
                onClick = onBackClick,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF101820)
                )
            ) {
                Text("Back")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = item.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(Color(0xFFE8EEF7))
                            .padding(20.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = item.name,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF101820)
                    )

                    Text(
                        text = "$${"%.2f".format(item.price)}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF6B35)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = item.description,
                        fontSize = 15.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Choose Size",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF101820),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OptionRow(
                        options = item.sizes,
                        selectedOption = selectedSize,
                        onOptionSelected = {
                            selectedSize = it
                        }
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Choose Color",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF101820),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OptionRow(
                        options = item.colors,
                        selectedOption = selectedColor,
                        onOptionSelected = {
                            selectedColor = it
                        }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            onAddToBag(
                                BagItem(
                                    item = item,
                                    selectedSize = selectedSize,
                                    selectedColor = selectedColor
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00A896),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = "Add to Shopping Bag",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShoppingBagPage(
    shoppingBag: List<BagItem>,
    onRemoveItem: (BagItem) -> Unit,
    onClearBag: () -> Unit
) {
    val totalPrice = shoppingBag.sumOf { it.item.price }

    Column {
        HeaderCard(
            title = "Shopping Bag",
            subtitle = "Review selected items and total price"
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (shoppingBag.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Text(
                    text = "Your shopping bag is empty.",
                    modifier = Modifier.padding(24.dp),
                    fontSize = 18.sp,
                    color = Color(0xFF101820)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(shoppingBag) { bagItem ->
                    BagItemCard(
                        bagItem = bagItem,
                        onRemoveClick = {
                            onRemoveItem(bagItem)
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF101820)
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp)
                ) {
                    Text(
                        text = "Total: $${"%.2f".format(totalPrice)}",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = onClearBag,
                        modifier = Modifier.fillMaxWidth(),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF6B35),
                            contentColor = Color.White
                        )
                    ) {
                        Text("Clear Shopping Bag")
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    currentScreen: Screen,
    bagCount: Int,
    onMainPageClick: () -> Unit,
    onShoppingBagClick: () -> Unit,
    onAccountClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(78.dp),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xE60B1F33)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 22.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(
                iconType = "home",
                label = "Home",
                selected = currentScreen is Screen.MainPage,
                onClick = onMainPageClick
            )

            Box {
                BottomNavItem(
                    iconType = "bag",
                    label = "Bag",
                    selected = currentScreen is Screen.ShoppingBag,
                    onClick = onShoppingBagClick
                )

                if (bagCount > 0) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(Color(0xFFFF6B35)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = bagCount.toString(),
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            BottomNavItem(
                iconType = "account",
                label = "Account",
                selected = currentScreen is Screen.Account,
                onClick = onAccountClick
            )
        }
    }
}

@Composable
fun BottomNavItem(
    iconType: String,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (selected) {
        Color(0xFFFF6B35)
    } else {
        Color.Transparent
    }

    val iconColor = if (selected) {
        Color.White
    } else {
        Color(0xFFE8EEF7)
    }

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable {
                onClick()
            }
            .background(backgroundColor)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (iconType) {
            "home" -> {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            "bag" -> {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Shopping Bag",
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }

            "account" -> {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Account",
                    tint = iconColor,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        Text(
            text = label,
            color = iconColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun HeaderCard(
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = 34.dp,
            topEnd = 34.dp,
            bottomStart = 10.dp,
            bottomEnd = 34.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xE60B1F33)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitle,
                color = Color(0xFFE8EEF7),
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .width(72.dp)
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF6B35))
            )
        }
    }
}

@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(
            topStart = 34.dp,
            topEnd = 10.dp,
            bottomStart = 10.dp,
            bottomEnd = 34.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xF2FFFFFF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = category.imageRes),
                contentDescription = category.name,
                modifier = Modifier
                    .size(115.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFFEAF2F8))
                    .padding(12.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = category.name,
                color = Color(0xFF101820),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ShopItemCard(
    item: ShopItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(
            topStart = 10.dp,
            topEnd = 34.dp,
            bottomStart = 34.dp,
            bottomEnd = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xF2FFFFFF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFFEAF2F8))
                    .padding(12.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF101820)
            )

            Text(
                text = "$${"%.2f".format(item.price)}",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFFF6B35)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Tap for details",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun OptionRow(
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { option ->
            val isSelected = option == selectedOption

            Button(
                onClick = {
                    onOptionSelected(option)
                },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) Color(0xFFFF6B35) else Color(0xFFE8EEF7),
                    contentColor = if (isSelected) Color.White else Color(0xFF101820)
                )
            ) {
                Text(option)
            }
        }
    }
}

@Composable
fun BagItemCard(
    bagItem: BagItem,
    onRemoveClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = bagItem.item.imageRes),
                contentDescription = bagItem.item.name,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFE8EEF7))
                    .padding(8.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = bagItem.item.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF101820)
                )

                Text(
                    text = "Size: ${bagItem.selectedSize}",
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )

                Text(
                    text = "Color: ${bagItem.selectedColor}",
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )

                Text(
                    text = "$${"%.2f".format(bagItem.item.price)}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFF6B35)
                )
            }

            TextButton(
                onClick = onRemoveClick
            ) {
                Text(
                    text = "Remove",
                    color = Color(0xFFFF6B35),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun AccountInfoRow(
    title: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            color = Color(0xFFE8EEF7),
            fontSize = 14.sp
        )

        Text(
            text = value,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}