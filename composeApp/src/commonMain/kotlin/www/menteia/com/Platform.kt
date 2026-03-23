package www.menteia.com

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform