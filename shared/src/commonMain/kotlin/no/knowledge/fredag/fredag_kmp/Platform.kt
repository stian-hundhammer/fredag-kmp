package no.knowledge.fredag.fredag_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform