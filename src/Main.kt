fun main() {
    println("Введите слова через пробел:")

    val input = readln().trim()

    if (input.isEmpty()) {
        println("Ошибка: вы ничего не ввели.")
        return
    }

    val words = input.split(" ")

    val nonEmptyWords = words.filter { it.isNotEmpty() }

    if (nonEmptyWords.isEmpty()) {
        println("Ошибка: нет корректных слов.")
        return
    }


    val groups = mutableMapOf<String, MutableList<String>>()

    for (word in nonEmptyWords) {

        val lowerWord = word.lowercase()

        val sortedLetters = lowerWord.toCharArray().sorted().joinToString("")

        if (!groups.containsKey(sortedLetters)) {
            groups[sortedLetters] = mutableListOf()
        }

        groups[sortedLetters]!!.add(word)
    }

    println("\nСгруппированные слова:")
    for (group in groups.values) {

        println(group.joinToString(", "))
    }
}