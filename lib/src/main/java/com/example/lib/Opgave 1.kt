package com.example.lib

class Article (
    val author: String,
    val title: String
) {
    override fun toString(): String {
        return "Article(author=$author; title=$title)"
    }
}

fun main(){
    val articleOne = Article("Gentleman Finn", "Sådan bliver du en rigtig Gentleman")
    val articleTwo = Article("Border Salsa", "Tæppe folding for en nybegynder")
    val articleThree = Article("Kresten Pikhår", "En livstid med uoriginale kaldenavne")
    val articleFour = Article("Sidney Krutzfeldt", "En guide til påskeferien")
    val articleFive = Article("Smokey Spartacus", "How to smoke and eat 101")

    val listOfArticles: MutableList<Article> = mutableListOf(articleOne, articleTwo, articleThree, articleFour, articleFive)

    listOfArticles.forEach { article -> println(article.toString()) }

}