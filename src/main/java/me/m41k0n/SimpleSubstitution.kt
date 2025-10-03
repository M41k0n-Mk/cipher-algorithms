fun substitute(text: String, mapping: Map<Char, Char>): String {
    return text.map { c ->
        mapping[c] ?: c
    }.joinToString("")
}

fun reverseMap(mapping: Map<Char, Char>): Map<Char, Char> =
    mapping.entries.associate { (k, v) -> v to k }

fun substituteDecipher(text: String, mapping: Map<Char, Char>): String {
    val decryptMap = reverseMap(mapping)
    return text.map { c ->
        decryptMap[c] ?: c
    }.joinToString("")
}

fun main() {
    val mapping = mapOf(
        'o' to 'e',
        'i' to 'c',
        'a' to 'x',
        'O' to 'E',
        'I' to 'C',
        'A' to 'X',
        'z' to 'b'
    )

    println("Digite o texto:")
    val text = readln()

    val ciphered = substitute(text, mapping)
    println("Texto cifrado: $ciphered")

    val deciphered = substituteDecipher(ciphered, mapping)
    println("Texto decifrado: $deciphered")
}