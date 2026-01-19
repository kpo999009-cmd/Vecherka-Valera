package ru.netology

fun main() {
    val price = 15000  // Сумма покупки
    val discountFirst = 100  // Скидка от первого лимита
    val discountFirstStart = 1_000  // Первый лимит для скидки
    val discountSecond = 0.95  // Скидка от второго лимита (5%)
    val discountSecondStart = 10_000  // Второй лимит для скидки
    val regularClient = true  // Постоянный покупатель
    val additionalDiscount = 0.99  // Скидка для постоянных покупателей (1%)

    var resultPrice: Int = if (price <= discountFirstStart) price
    else if (price > discountFirstStart && price <= discountSecondStart) price - discountFirst
    else (price * discountSecond).toInt()
    if (regularClient) resultPrice = (additionalDiscount * resultPrice).toInt()
    println(resultPrice)
}