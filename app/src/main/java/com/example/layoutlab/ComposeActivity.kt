package com.example.layoutlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.layoutlab.ui.TaskListScreen

/** 实验2-5：使用 Jetpack Compose 实现任务清单布局 */
class ComposeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TaskListScreen()
            }
        }
    }
}
