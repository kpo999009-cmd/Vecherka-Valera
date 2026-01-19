fun main() {
    val amount = 100000
    val commissionRate = 0.0075
    val minCommission = 3500
    val calculatedCommission = (amount * commissionRate).toLong()
    val finalCommission = if (calculatedCommission < minCommission) minCommission else calculatedCommission
    println("Сумма перевода: $amount коп.")
    println("Комиссия составит: $finalCommission коп.")
}

