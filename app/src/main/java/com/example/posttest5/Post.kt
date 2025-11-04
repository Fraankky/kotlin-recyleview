package com.example.posttest5

data class Post(
    val id: Int,
    val username: String,
    val userAvatar: Int,
    val postImage: Int,
    val caption: String
)

class Story(
    val username: String,
    val avatar: Int
)