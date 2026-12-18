package com.example.layoutlab.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ThemeRed = Color(0xFFB71C1C)

data class StudyTask(val name: String, val done: Boolean)

@Composable
fun TaskListScreen() {
    val tasks = remember {
        mutableStateListOf(
            StudyTask("学习 Column 和 Row", true),
            StudyTask("学习状态管理", false),
            StudyTask("完成 Compose 实验", false)
        )
    }
    var input by remember { mutableStateOf("") }
    val doneCount = tasks.count { it.done }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF7F7F7)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "课程学习任务",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = ThemeRed
            )

            Spacer(Modifier.height(14.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("请输入学习任务", fontSize = 14.sp) },
                    singleLine = true
                )
                Spacer(Modifier.width(10.dp))
                Button(
                    onClick = {
                        val name = input.trim()
                        if (name.isNotEmpty()) {
                            tasks.add(StudyTask(name, false))
                            input = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ThemeRed)
                ) {
                    Text("添加")
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "已完成：$doneCount / ${tasks.size}",
                fontSize = 13.sp,
                color = Color(0xFF757575)
            )

            Spacer(Modifier.height(10.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(tasks) { index, task ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = task.done,
                                onCheckedChange = { checked ->
                                    tasks[index] = task.copy(done = checked)
                                },
                                colors = CheckboxDefaults.colors(checkedColor = ThemeRed)
                            )
                            Text(
                                text = task.name,
                                modifier = Modifier.weight(1f),
                                fontSize = 15.sp,
                                color = if (task.done) Color(0xFF9E9E9E) else Color(0xFF212121),
                                textDecoration = if (task.done) TextDecoration.LineThrough else null
                            )
                            TextButton(onClick = { tasks.removeAt(index) }) {
                                Text("删除", color = ThemeRed, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
