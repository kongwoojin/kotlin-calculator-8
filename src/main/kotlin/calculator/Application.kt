package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    val numbers = Console.readLine().splitWithSeparator()
    println("결과 : ${numbers.sum()}")
}

private fun String.splitWithSeparator(): List<Int> {
    return replace(",", ":").split(":").map {
        it.toInt()
    }
}
