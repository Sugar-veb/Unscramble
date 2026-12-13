package com.example.unscramble.ui.test

import com.example.unscramble.data.allWords

fun getUnscrambledWord(scrambledWord: String): String {
    return allWords.first { word ->
        word.toCharArray().sorted() == scrambledWord.toCharArray().sorted()
    }
}