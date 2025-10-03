package me.m41k0n

fun monoalphabeticCipher(text: String, key: String): String {
    val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val lowerAlphabet = "abcdefghijklmnopqrstuvwxyz"

    val encryptMap = alphabet.zip(key.uppercase()).toMap() +
            lowerAlphabet.zip(key.lowercase()).toMap()

    return text.map { c ->
        encryptMap[c] ?: c
    }.joinToString("")
}

fun monoalphabeticDecipher(text: String, key: String): String {
    val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val lowerAlphabet = "abcdefghijklmnopqrstuvwxyz"

    val decryptMap = key.uppercase().zip(alphabet).toMap() +
            key.lowercase().zip(lowerAlphabet).toMap()

    return text.map { c ->
        decryptMap[c] ?: c
    }.joinToString("")
}

fun main() {
    println("Digite o texto:")
    val text = readln()

    val key = "QWERTYUIOPASDFGHJKLZXCVBNM"

    val ciphered = monoalphabeticCipher(text, key)
    val deciphered = monoalphabeticDecipher(ciphered, key)
    println("Texto cifrado: $ciphered")
    println("Texto decifrado: $deciphered")
}