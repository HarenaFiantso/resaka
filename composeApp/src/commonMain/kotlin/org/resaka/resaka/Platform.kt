package org.resaka.resaka

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform