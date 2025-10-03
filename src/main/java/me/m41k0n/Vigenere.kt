package me.m41k0n

fun vigenereEncrypt(plain: String, key: String): String {
    val fullKey = key.repeat((plain.length / key.length) + 1).substring(0, plain.length)
    return plain.mapIndexed { i, c ->
        when (c) {
            in 'A'..'Z' -> {
                val shift = fullKey[i].uppercaseChar() - 'A'
                ((c - 'A' + shift) % 26 + 'A'.code).toChar()
            }
            in 'a'..'z' -> {
                val shift = fullKey[i].lowercaseChar() - 'a'
                ((c - 'a' + shift) % 26 + 'a'.code).toChar()
            }
            else -> c
        }
    }.joinToString("")
}

fun vigenereDecrypt(cipher: String, key: String): String {
    val fullKey = key.repeat((cipher.length / key.length) + 1).substring(0, cipher.length)
    return cipher.mapIndexed { i, c ->
        when (c) {
            in 'A'..'Z' -> {
                val shift = fullKey[i].uppercaseChar() - 'A'
                ((c - 'A' - shift + 26) % 26 + 'A'.code).toChar()
            }
            in 'a'..'z' -> {
                val shift = fullKey[i].lowercaseChar() - 'a'
                ((c - 'a' - shift + 26) % 26 + 'a'.code).toChar()
            }
            else -> c
        }
    }.joinToString("")
}

fun main() {
    println("Digite o texto:")
    val text = readln()
    println("Digite a chave da cifra (apenas letras):")
    val key = readln().filter { it.isLetter() }

    println("Escolha: (1) Cifrar, (2) Decifrar")
    when (readln()) {
        "1" -> println("Texto cifrado: ${vigenereEncrypt(text, key)}")
        "2" -> println("Texto decifrado: ${vigenereDecrypt(text, key)}")
        else -> println("Opção inválida")
    }
}