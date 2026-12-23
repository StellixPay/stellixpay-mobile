package org.stellixpay.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform