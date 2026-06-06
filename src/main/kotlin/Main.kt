package ru.netology

val count = 10001
var bayer = true
var sum = 0

fun main() {
    if (count >= 0 && count <= 1000) {
        sum = count
    } else if (count >= 1001 && count <= 10000) {
        sum = count - 100
    } else if(count > 10000 && count > 10000) {
        sum = (count * 0.95).toInt()
    }
    if (bayer == true) {
        sum = (sum * 0.99).toInt()
    }
    println("Ваша сумма заказа составила $sum")
}
