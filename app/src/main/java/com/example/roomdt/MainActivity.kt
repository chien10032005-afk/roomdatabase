package com.example.roomdt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.roomdt.ui.theme.RoomdtTheme
import androidx.room.Room
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import android.widget.Toast
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.foundation.clickable
import android.R.attr.dialogMessage
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomdtTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Quản lí sv",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val db = Room.databaseBuilder(
        LocalContext.current,
        StudentDB::class.java, "student-db"
).allowMainThreadQueries().build()

    val listStudents by remember {
        mutableStateOf(db.studentDao().getAll())
    }



    Column(Modifier.fillMaxWidth()) {
        Text(
            text = "Quan ly Sinh vien",
            style = MaterialTheme.typography.titleLarge
        )

        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)) {
            OutlinedTextField(
                label = { Text("Ho ten") },
                value = hoten,
                onValueChange = { hoten = it },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedTextField(
                label = { Text("MSSV ") },
                value = mssv,
                onValueChange = { mssv = it },
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)) {
            OutlinedTextField(
                label = { Text("Diem TB") },
                value = diemTB.toString(),
                onValueChange = { diemTB = it.toFloat() },
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(16.dp))

            OutlinedTextField(
                label = { Text("Da ra truong?") },
                value = daratruong.toString(),
                onValueChange = { daratruong = it.toBoolean() },
                modifier = Modifier.weight(1f)
            )
        }


        Button(onClick = {
            if (hoten.trim().equals("") || mssv.trim().equals("") ||  diemTB == null || daratruong == null) {
                Toast.makeText(context, "Chua dien du thong tin!", Toast.LENGTH_SHORT).show()
            } else {
                db.studentDAO().insert(
                    StudentModel(
                        hoten = hoten,
                        mssv = mssv,
                        diemTB = diemTB,
                        daratruong = daratruong
                    )
                )

            }

            listStudents = db.studentDao().getAll()
        }) {
            Text(text = "Thêm SV")
        }

        LazyColumn {

            items(listStudents) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable {
                            dialogMessage = it.getThongtin()
                            showDialogThongtinSV = true
                        }
                ) {
                    Text(modifier = Modifier.weight(1f), text = it.uid.toString())
                    Text(modifier = Modifier.weight(1f), text = it.hoten.toString())
                    Text(modifier = Modifier.weight(1f), text = it.mssv.toString())
                    Text(modifier = Modifier.weight(1f), text = it.diemTB.toString())
                    Text(modifier = Modifier.weight(1f), text = it.daratruong.toString())
                }
                Divider()
            }
        }
    }

}
}
