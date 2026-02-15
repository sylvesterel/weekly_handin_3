package com.example.lib

import java.util.Date

var redditId: Int = 0;
val listOfRedditPost: MutableList<RedditPost> = mutableListOf()
class RedditPost (
    val author: String,
    val title: String,
    private val upVotes: Int = 1,
    private val downVotes: Int = 0,
    internal val id: Int = redditId + 1,
    internal val createdDate: Date = Date()
) {
    init {
        redditId += 1
    }

    internal fun getVoteBalance(): Int {
        return upVotes - downVotes
    }

    override fun toString(): String {
        val voteBalance: Int = getVoteBalance()
        return "RedditPost(id=$id, author=$author, title=$title, createdDate=$createdDate, votes=$voteBalance)"
    }

    fun makePostPublic() {
        listOfRedditPost.add(this)
    }
}

class RedditFrontPage() {
    fun getListOfRedditPosts() {
        listOfRedditPost.forEach { redditPost -> println(redditPost.toString()) }
    }

    fun deleteRedditPost(id: Int) {
        listOfRedditPost.removeAt(id-1)
    }
}

fun main(){
    val redditPost = RedditPost("TheOgSixSevener", "Jeg har lige set Border Salsa i virkeligheden!")
    println(redditPost.toString())
    redditPost.makePostPublic()
}
