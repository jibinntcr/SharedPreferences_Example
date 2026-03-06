package com.example.sharedpreferences_06march26

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// BITS Pilani Theme Colors
val BitsBlue = Color(0xFF003366)
val BitsRed = Color(0xFFC41230)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    SharedPreferencesBitsDemo()
                }
            }
        }
    }
}

@Composable
fun SharedPreferencesBitsDemo() {
    val context = LocalContext.current

    // --- STEP 1: INITIALIZE SHARED PREFERENCES ---
    // This creates/opens a file named "bits_student_prefs.xml"
    // MODE_PRIVATE ensures only THIS app can read this specific notebook [cite: 97, 109]
    val sharedPrefs = context.getSharedPreferences("bits_student_prefs", Context.MODE_PRIVATE)

    // UI State variables (Short-term memory)
    var studentName by remember { mutableStateOf("") }
    var isRegularStudent by remember { mutableStateOf(false) }
    var savedDisplayData by remember { mutableStateOf("No data loaded from storage yet.") }

    Column(modifier = Modifier.fillMaxSize()) {

        // --- HEADER ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BitsBlue)
                .padding(top = 40.dp, bottom = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("BITS PILANI - WILP", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier.padding(24.dp).weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Storage Demo: SharedPreferences", color = BitsBlue, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(20.dp))

            // USER INPUTS
            OutlinedTextField(
                value = studentName,
                onValueChange = { studentName = it },
                label = { Text("Student Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
                Text("Is WILP Student?")
                Checkbox(checked = isRegularStudent, onCheckedChange = { isRegularStudent = it })
            }

            Spacer(modifier = Modifier.height(20.dp))

            // --- STEP 2: SAVING DATA (The "Write" Action) ---
            Button(
                onClick = {
                    // A. Open the Editor (The "Pen") [cite: 101, 111]
                    val editor = sharedPrefs.edit()

                    // B. Write data using specific "Keys" [cite: 112, 113]
                    // Think of these keys as labels on a locker
                    editor.putString("key_name", studentName)
                    editor.putBoolean("key_wilp", isRegularStudent)

                    // C. COMMIT THE CHANGES [cite: 104, 118]
                    // apply() saves the data in the background (asynchronously)
                    editor.apply()

                    Toast.makeText(context, "Data Saved to Storage!", Toast.LENGTH_SHORT).show()
                },
                colors = ButtonDefaults.buttonColors(containerColor = BitsRed),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("SAVE DATA")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // --- STEP 3: READING DATA (The "Load" Action) ---
            Button(
                onClick = {
                    // Read values using the same keys used during saving [cite: 121]
                    // We provide "Default Values" (e.g., "N/A" or false) if the file is empty [cite: 122, 125]
                    val name = sharedPrefs.getString("key_name", "N/A") ?: "N/A"
                    val isWilp = sharedPrefs.getBoolean("key_wilp", false)

                    savedDisplayData = "Last Saved Name: $name\nWILP Status: $isWilp"
                },
                colors = ButtonDefaults.buttonColors(containerColor = BitsBlue),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("READ SAVED DATA")
            }

            Spacer(modifier = Modifier.height(30.dp))

            // RESULT DISPLAY
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F4F8)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = savedDisplayData, modifier = Modifier.padding(16.dp), color = BitsBlue)
            }
        }

        // --- FOOTER ---
        Box(
            modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Knowledge is Power - Software Development for Portable Devices", fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}