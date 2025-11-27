package com.example.myapplication27

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication27.ui.theme.MyApplication27Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication27Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegexPractika(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun RegexPractika(modifier: Modifier) {

    var text by remember {
        mutableStateOf(
            "Today, 14.11.2025, I woke up at 08:35. It was cold outside, but my mood was excellent.\n" +
                    "My younger sister answered the phone call and said: 'Hello', then 'Yes?', and then 'Mom is busy'.\n" +
                    "Later she also said: 'Who is this?', 'I don't know', 'Call back later'.\n" +
                    "We agreed to meet at 18:20 by the bus stop.\n" +
                    "I was working on the project, rewriting, taking notes and reviewing my notes.\n" +
                    "Writing code is an exciting activity, especially when you rewrite and fix errors.\n" +
                    "Yesterday, 13.11.2025, I went to bed at 23:10, so today I feel normal.\n"
        )
    }
    var wordTarget by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(56.dp).verticalScroll(rememberScrollState())) {

        Text("Введите слово или корень:")

        TextField(
            value = wordTarget,
            onValueChange = { wordTarget = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            if (wordTarget.isBlank()){
                result = ""
                return@Button
            }
            val regex = Regex("\\b${wordTarget}\\b", RegexOption.IGNORE_CASE)

            result = if (regex.containsMatchIn(text)) {
                "Слово найдено!"
            } else {
                "Слово не найдено."
            }
        }) {
            Text("Поиск точного слова")
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = {

            if (wordTarget.isBlank()){
                result = ""
                return@Button
            }

            val regex = Regex("\\b${wordTarget}\\w*\\b", RegexOption.IGNORE_CASE)
            val matches = regex.findAll(text).toList()

            result = if (matches.isNotEmpty()) {
                "Найдено слов: ${matches.size}\n" +
                        matches.joinToString("\n") { it.value }
            } else {
                "По корню ничего не найдено."
            }

        }) {
            Text("Поиск по корню (окончания)")
        }

        Button(onClick = {
            if (wordTarget.isBlank()) {
                result = ""
                return@Button
            }

                val regex = Regex("\\b${wordTarget}\\w*", RegexOption.IGNORE_CASE)
                val matches = regex.findAll(text).toList()
                val unionmatches = matches.map{it.value}.distinct()
            result = if (unionmatches.isNotEmpty()){
                "Найденно уникальных слов: ${unionmatches.size}\n" +
                        unionmatches.joinToString("\n")
            } else{"Cлово с таким корнем не найдено"}
        }) {
            Text(("Поиск слов по корню"))
        }

        Button(onClick = {

            val regex = Regex("\\b\\w{6,}\\b", RegexOption.IGNORE_CASE)
            val mathes = regex.findAll(text).toList()
            val count = mathes.size

            var listOfWord = ""
            for (match in mathes){
                listOfWord += match.value + "\n"
            }

            result = "Найдено слов с длинной больше 5 символов$count\n$listOfWord"
        }) {
            Text("Поиск слов от 5 символов")
        }


        Button(onClick = {
            val regex = Regex("\\b\\d{2}\\.\\d{2}\\.\\d{4}\\b")
            val metches = regex.findAll(text).toList()

            var date = ""
            for (match in metches){
                date += match.value + "\n"
            }
            result = "Найдено даты:${metches.size}\n$date"
        }) {Text("Поиск дат")}

        Button(onClick = {
            val regex = Regex("\\b\\d{2}:\\d{2}\\b")
            val matches = regex.findAll(text).toList()

            var time = ""
            for (match in matches){
                time += match.value + "\n"
            }
            result = "Найдено время:${matches.size}\n$time"
        }) {Text("Поиск времени") }

        Button(onClick = {
            if (wordTarget.isBlank()){
                result = ""
                return@Button
            }
            val regex = Regex(wordTarget, RegexOption.IGNORE_CASE)
            val parse = text.split(regex)

            val builder = StringBuilder()
            builder.append("Текст разделен на ${parse.size} частей\n")

            parse.forEachIndexed { index, parse ->
                builder.append("Часть ${index+1}:\n$parse\n\n")

                result = builder.toString()
            }
        }) {Text("Разделить текст по слову") }

        Button(onClick = {
            val chaildWord = listOf(
                "hello",
                "yes\\?",
                "mom is busy",
                "who is this\\?",
                "i don't know",
                "call back later"
            )
            val pattern = chaildWord.joinToString("|") { "\\b$it\\b" }
            val regex = Regex(pattern, RegexOption.IGNORE_CASE)

            val matches = regex.findAll(text).toList()

            var childText = ""
            for (match in matches){
                childText += match.value + "\n"
            }

            result = if (matches.isNotEmpty()){
                "Ответы ребенка найдено: ${matches.size}\n$childText"
            }else{"Ответов ребенка не надено"}

        }) {Text("Найти ответы ребенка") }

        Spacer(Modifier.height(16.dp))

        Text("Результат:")
        Text(result)
    }
}
