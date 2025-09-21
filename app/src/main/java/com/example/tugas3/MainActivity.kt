package com.example.tugas3

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.*
import java.util.Locale


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RegistrationScreen()
                }
            }
        }
    }
}

@Composable
fun RegistrationScreen() {
    val context = LocalContext.current

    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tglLahir by remember { mutableStateOf("") }

    // Date picker
    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePicker = DatePickerDialog(
        context,
        { _, y, m, d ->
            // format dd-mm-yyyy
            val m1 = m + 1
            tglLahir = String.format(Locale.getDefault(), "%02d-%02d-%04d", d, m1, y)
        },
        year,
        month,
        day
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Live preview at top: tampilkan NIM dan Nama masing-masing
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "Preview:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Nama: ${nim.ifBlank { "Andhika Daniswara Hidayat" }}")
                Text(text = "NIM: ${nama.ifBlank { "235150407111038" }}")
            }
        }

        // Form
        OutlinedTextField(
            value = nim,
            onValueChange = { nim = it },
            label = { Text("NIM") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        OutlinedTextField(
            value = tglLahir,
            onValueChange = { tglLahir = it },
            label = { Text("Tanggal Lahir (ketuk untuk memilih)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true,
            readOnly = true,
            trailingIcon = {
                TextButton(onClick = { datePicker.show() }) {
                    Text("Pilih")
                }
            }
        )

        Button(
            onClick = {
                // simple validation
                when {
                    nim.isBlank() -> Toast.makeText(context, "NIM wajib diisi", Toast.LENGTH_SHORT).show()
                    nama.isBlank() -> Toast.makeText(context, "Nama wajib diisi", Toast.LENGTH_SHORT).show()
                    email.isBlank() -> Toast.makeText(context, "Email wajib diisi", Toast.LENGTH_SHORT).show()
                    tglLahir.isBlank() -> Toast.makeText(context, "Tanggal lahir wajib diisi", Toast.LENGTH_SHORT).show()
                    else -> {
                        Toast.makeText(context, "Berhasil daftar:\n$nim - $nama", Toast.LENGTH_LONG).show()
                        // di sini bisa ditambahkan logika simpan ke ViewModel / server
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationPreview() {
    MaterialTheme {
        RegistrationScreen()
    }
}
