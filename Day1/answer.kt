import java.io.File

fun main() {
    println("Hello World")
    val input = File("input.txt").readText()
    val numbers = input.split("\n").map { it.toInt() }
    val frequencyMap = numbers.groupingBy { it }.eachCount()
    val sortedFrequencyMap = frequencyMap.entries.sortedByDescending { it.value }
    val top3 = sortedFrequencyMap.take(3)
    println("Answer 1: ${top3[0].key * top3[1].key * top3[2].key}")
    val bottom3 = sortedFrequencyMap.takeLast(3)
    println("Answer 2: ${bottom3[0].key * bottom3[1].key * bottom3[2].key}")
}
