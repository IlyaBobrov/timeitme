package com.asprog.timeitme

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform