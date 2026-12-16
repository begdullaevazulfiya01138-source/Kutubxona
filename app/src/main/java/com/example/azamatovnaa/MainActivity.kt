package com.example.azamatovnaa


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat.enableEdgeToEdge
import kotlinx.coroutines.launch
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp)
                    ) {
                        Spacer(modifier = Modifier.height(24.dp))
                        KutubxonaEkrani()
                    }
                }
            }
        }
    }
}

//@Composable
//fun Kartochka(ism: String, ball: Int) {
//    Text(text = "$ism - $ball ball")
//}
//
//@Composable
//fun Ekran(modifier: Modifier = Modifier) {
//    Column(modifier = modifier) {
//        Kartochka(ism = "Aziz", ball = 85)
//        Kartochka(ism = "Malika", ball = 95)
//        Kartochka(ism = "Bobur", ball = 72)
//    }
//}
//
//@Composable
//fun Hisoblagich() {
//    var son by remember { mutableStateOf(0) }
//    Column {
//        Text("Bosildi: $son", fontSize = 34.sp)
//        Button(onClick = { son++ }) {
//            Text("Bosing")
//        }
//    }
//}

//@Composable
//fun IsmKiritish() {
//    var ism by remember { mutableStateOf("") }
//    var parol by remember { mutableStateOf("") }
//
//    Column {
//        TextField(
//            value = ism,
//            onValueChange = { ism = it },
//            label = { Text("Ismingizni kiriting") }
//        )
//        Text("Kiritilgan ism: $ism")
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        OutlinedTextField(
//            value = parol,
//            onValueChange = { parol = it },
//            label = { Text("Parol") },
//            singleLine = true,
//            visualTransformation = PasswordVisualTransformation()
//        )
//        Image(
//            painter = painterResource(id = R.drawable.img_1),
//            contentDescription = "Ilova logotipi",
//            contentScale = ContentScale.Crop,
//            modifier = Modifier.size(280.dp).clip(CircleShape)
//        )
//
//    }
//}

//@Composable
//fun Salom(){
//    var ism by remember {mutableStateOf("")}
//    var salom by remember {mutableStateOf("")}
//
//    Column(Modifier.padding(24.dp),
//        verticalArrangement = Arrangement.spacedBy(16.dp)) {
//    OutlinedTextField(value = ism, onValueChange = {ism = it},
//        label = {Text("Ismingiz")})
//        Button(onClick = { salom = "Salom, $ism!" }) {
//            Text("Salomlash")
//        }
//        if (salom != "") {
//            Card { Text(salom, Modifier.padding(16.dp)) }
//        }
//    }
//}

//@Composable
//fun Tugmalar(){
//    Row(
//        modifier = Modifier.fillMaxSize(),
//        horizontalArrangement = Arrangement.SpaceEvenly,
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Button(onClick = { }) { Text("Qoshish") }
//        Button(onClick = { }) { Text("Ochirish") }
//        Button(onClick = { }) { Text("Yangilash") }
//    }
//}
//
//@Composable
//fun Banner(){
//    Box(
//        modifier = Modifier.size(150.dp).background(Color.Blue),
//        contentAlignment = Alignment.BottomCenter
//    ){
//        Text("Gozzal tabiat", color = Color.White)
//        Text(
//            "Yangi", color = Color.White,
//            modifier = Modifier.align(Alignment.TopEnd)
//        )
//    }
//
//
//}


//@Composable
//fun TEST(){
//    Image(
//        painter = painterResource(R.drawable.img_1),
//        contentDescription = "Kitob muqovasi",
//        contentScale = ContentScale.Crop,
//        modifier = Modifier
//            .size(150.dp)
//            .clip(RoundedCornerShape(16.dp))
//            .border(3.dp, Color.Gray, RoundedCornerShape(16.dp))
//    )
//
//}







data class Kitob(
    val id: String = UUID.randomUUID().toString(),
    val nomi: String,
    val muallif: String,
    val oqilgan: Boolean = false,
    val yoqdi: Boolean = false
)

val boshlangichKitoblar = listOf(
    Kitob(nomi = "Atom odatlar", muallif = "Jeyms Klir", oqilgan = true, yoqdi = true),
    Kitob(nomi = "War and Peace", muallif = "Leo Tolstoy"),
    Kitob(nomi = "Kichkina shahzoda", muallif = "Antuan de Sent-Ekzyuperi", oqilgan = true, yoqdi = true),
    Kitob(nomi = "Jinoyat va jazo", muallif = "Fyodor Dostoyevskiy"),
    Kitob(nomi = "Alkimyogar", muallif = "Paulo Koelyo", oqilgan = true)
)

@Composable
private fun KutubxonaLogo(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
    ) {
        Icon(
            imageVector = Icons.Rounded.AutoStories,
            contentDescription = "Логотип библиотеки",
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.size(22.dp)
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(5.dp)
                .size(7.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KutubxonaEkrani() {
    val kitoblar = remember { mutableStateListOf<Kitob>().apply { addAll(boshlangichKitoblar) } }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    var qidiruvMatni by remember { mutableStateOf("") }
    var sheetOchiq by remember { mutableStateOf(false) }
    var yangiNomi by remember { mutableStateOf("") }
    var yangiMuallif by remember { mutableStateOf("") }

    val saralanganKitoblar by remember {
        derivedStateOf {
            val soz = qidiruvMatni.trim()
            if (soz.isEmpty()) {
                kitoblar.toList()
            } else {
                kitoblar.filter {
                    it.nomi.contains(soz, ignoreCase = true) ||
                            it.muallif.contains(soz, ignoreCase = true)
                }
            }
        }
    }

    val oqilganSoni by remember {
        derivedStateOf { kitoblar.count { it.oqilgan } }
    }

    val yoqqanSoni by remember {
        derivedStateOf { kitoblar.count { it.yoqdi } }
    }

    fun yopishVaTozalash() {
        yangiNomi = ""
        yangiMuallif = ""
        sheetOchiq = false
    }

    fun saqlashKitob() {
        val nom = yangiNomi.trim()
        val muallif = yangiMuallif.trim()
        if (nom.isNotEmpty() && muallif.isNotEmpty()) {
            kitoblar.add(0, Kitob(nomi = nom, muallif = muallif))
            yopishVaTozalash()
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        KutubxonaLogo()
                        Column {
                            Text(
                                text = "Mening kutubxonam",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${kitoblar.size} ta kitob • $oqilganSoni o'qilgan • $yoqqanSoni yoqqan",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { sheetOchiq = true },
                icon = { Icon(Icons.Rounded.Add, contentDescription = "Qo'shish") },
                text = { Text("Kitob qo'shish") },
                shape = RoundedCornerShape(18.dp),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            OutlinedTextField(
                value = qidiruvMatni,
                onValueChange = { qidiruvMatni = it },
                placeholder = { Text("Nomi yoki muallif bo'yicha qidirish...") },
                leadingIcon = {
                    Icon(Icons.Rounded.Search, contentDescription = null)
                },
                trailingIcon = {
                    if (qidiruvMatni.isNotEmpty()) {
                        IconButton(onClick = { qidiruvMatni = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = "Tozalash")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (saralanganKitoblar.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(44.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = if (kitoblar.isEmpty()) "Kutubxona hozircha bo'sh" else "Hech narsa topilmadi",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = if (kitoblar.isEmpty()) {
                                "Yangi kitob qo'shish uchun pastdagi tugmani bosing"
                            } else {
                                "Boshqa kalit so'z bilan qidirib ko'ring"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 4.dp,
                        bottom = 96.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(saralanganKitoblar, key = { it.id }) { kitob ->
                        KitobKartochkasi(
                            kitob = kitob,
                            onToggleOqilgan = {
                                val index = kitoblar.indexOfFirst { it.id == kitob.id }
                                if (index != -1) {
                                    kitoblar[index] = kitob.copy(oqilgan = !kitob.oqilgan)
                                }
                            },
                            onToggleYoqdi = {
                                val index = kitoblar.indexOfFirst { it.id == kitob.id }
                                if (index != -1) {
                                    kitoblar[index] = kitob.copy(yoqdi = !kitob.yoqdi)
                                }
                            },
                            onDelete = {
                                val index = kitoblar.indexOfFirst { it.id == kitob.id }
                                if (index != -1) {
                                    val ochirilgan = kitoblar.removeAt(index)
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        val natija = snackbarHostState.showSnackbar(
                                            message = "\"${ochirilgan.nomi}\" o'chirildi",
                                            actionLabel = "Qaytarish",
                                            duration = SnackbarDuration.Short
                                        )
                                        if (natija == SnackbarResult.ActionPerformed) {
                                            val insertIndex = index.coerceIn(0, kitoblar.size)
                                            kitoblar.add(insertIndex, ochirilgan)
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }

        if (sheetOchiq) {
            ModalBottomSheet(
                onDismissRequest = { yopishVaTozalash() },
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Yangi kitob qo'shish",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )

                    OutlinedTextField(
                        value = yangiNomi,
                        onValueChange = { yangiNomi = it },
                        label = { Text("Kitob nomi") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = yangiMuallif,
                        onValueChange = { yangiMuallif = it },
                        label = { Text("Muallif") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                saqlashKitob()
                            }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = { saqlashKitob() },
                        enabled = yangiNomi.isNotBlank() && yangiMuallif.isNotBlank(),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text("Saqlash")
                    }
                }
            }
        }
    }
}

@Composable
private fun KitobKartochkasi(
    kitob: Kitob,
    onToggleOqilgan: () -> Unit,
    onToggleYoqdi: () -> Unit,
    onDelete: () -> Unit
) {
    val boshHarf = kitob.nomi.firstOrNull()?.uppercaseChar()?.toString() ?: "?"

    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 4.dp, top = 14.dp, bottom = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        if (kitob.oqilgan) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.primaryContainer
                        }
                    )
            ) {
                Text(
                    text = boshHarf,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (kitob.oqilgan) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    }
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = kitob.nomi,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = kitob.muallif,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (kitob.oqilgan || kitob.yoqdi) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (kitob.oqilgan) {
                            Text(
                                text = "O'qilgan",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (kitob.yoqdi) {
                            Text(
                                text = "Yoqdi",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }

            IconButton(onClick = onToggleYoqdi) {
                Icon(
                    imageVector = if (kitob.yoqdi) {
                        Icons.Rounded.Favorite
                    } else {
                        Icons.Rounded.FavoriteBorder
                    },
                    contentDescription = if (kitob.yoqdi) "Не нравится" else "Нравится",
                    tint = if (kitob.yoqdi) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }

            IconButton(onClick = onToggleOqilgan) {
                Icon(
                    imageVector = if (kitob.oqilgan) {
                        Icons.Rounded.CheckCircle
                    } else {
                        Icons.Rounded.RadioButtonUnchecked
                    },
                    contentDescription = "O'qilgan deb belgilash",
                    tint = if (kitob.oqilgan) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = "O'chirish",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}





















































