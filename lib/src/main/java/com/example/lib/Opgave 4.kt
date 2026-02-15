package com.example.lib

fun main () {
    val words = listOf("apple", "banana", "apple", "orange", "banana", "apple", "orange", "banana", "apple","banana", "apple", "orange", "banana","banana", "apple", "orange", "apple", "orange", "banana")
    println(getEachWordAmount(words))
}

fun getEachWordAmount(list: List<String>): String {
    val mutableMap: MutableMap<String, Int> = mutableMapOf()

    for (word in list) {
        mutableMap[word] = (mutableMap[word] ?: 0) + 1
    }

    return mutableMap.toString()
}