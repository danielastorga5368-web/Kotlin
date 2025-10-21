package com.example.multiplicaciones

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ViewModel : ViewModel(){

    var inputText by mutableStateOf("")
    var resultList by mutableStateOf<List<String>>(emptyList())

    var kmInput by mutableStateOf("")
    var metersResult by mutableStateOf("")

    fun onInputChange(newText: String) {
        if (newText.all { it.isDigit() }) {
            inputText = newText
        }
    }

    fun generateTable() {
        val number = inputText.toIntOrNull()
        resultList = if (number != null) {
            (1..10).map { "$number x $it = ${number * it}" }
        } else {
            listOf("Introduce un número válido.")
        }
    }

    fun onKmInputChange(newText: String) {
        if (newText.all { it.isDigit() || it == '.' }) {
            kmInput = newText
        } else if (newText.isEmpty()) {
            kmInput = ""
        }
    }

    fun convertKmToMeters() {
        val km = kmInput.toDoubleOrNull()
        metersResult = if (km != null) {
            (km * 1000).toString() + " metros"
        } else {
            "Introduce un número válido."
        }
    }

}