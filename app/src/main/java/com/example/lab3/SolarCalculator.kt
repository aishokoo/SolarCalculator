package com.example.solarcalculator

import kotlin.math.exp
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sqrt

object SolarCalculator {

    data class CalculationResults(
        val pd: Double,
        val deltaW1Percent: Double,
        val w1: Double,
        val d1Percent: Double,
        val w2: Double,
        val p1: Double,
        val sh1: Double,
        val loss: Double,
        val deltaW2Percent: Double,
        val w3: Double,
        val d2Percent: Double,
        val w4: Double,
        val p2: Double,
        val sh2: Double,
        val profit: Double
    )

    fun calculateResults(
        pc: Double,
        sigma1: Double,
        sigma2: Double,
        b: Double
    ): CalculationResults {
        //Нормальний закон потужності (до вдосконалення)
        val expDegree = 0.0625 / (2 * sigma1.pow(2))
        val pdNumerator = exp(-expDegree)
        val pdDenominator = sigma1 * sqrt(2 * PI)
        val pd = pdNumerator / pdDenominator

        //Частка енергії, що генерується без небалансів (до вдосконалення)
        val deltaW1 = pd * 0.5
        val deltaW1Percent = deltaW1 * 100

        //Енергія W1
        val w1 = pc * 24 * deltaW1

        //Прибуток P1
        val p1 = w1 * b

        //Енергія W2
        val w2 = pc * 24 * (1 - deltaW1)
        val d1Percent = (1 - deltaW1) * 100

        //Штраф Sh1
        val sh1 = w2 * b

        //Збиток
        val loss = sh1 - p1

        // Після вдосконалення системи
        val deltaW2 = 0.68
        val deltaW2Percent = deltaW2 * 100

        //Енергія W3
        val w3 = pc * 24 * deltaW2

        //Прибуток P2
        val p2 = w3 * b

        //Енергія W4
        val w4 = pc * 24 * (1 - deltaW2)
        val d2Percent = (1 - deltaW2) * 100

        //Штраф Sh2
        val sh2 = w4 * b

        //прибуток після вдосконалення
        val profit = p2 - sh2

        return CalculationResults(
            pd = pd,
            deltaW1Percent = deltaW1Percent,
            w1 = w1,
            d1Percent = d1Percent,
            w2 = w2,
            p1 = p1,
            sh1 = sh1,
            loss = loss,
            deltaW2Percent = deltaW2Percent,
            w3 = w3,
            d2Percent = d2Percent,
            w4 = w4,
            p2 = p2,
            sh2 = sh2,
            profit = profit
        )
    }

    fun formatResults(results: CalculationResults): String {
        val output = StringBuilder()

        output.append("До вдосконалення системи:\n")
        output.append("Нормальний закон потужності: ${"%.2f".format(results.pd)} МВт\n")
        output.append("Частка енергії, що генерується без небалансів: ${"%.0f".format(results.deltaW1Percent)}%\n")
        output.append("За ${"%.0f".format(results.deltaW1Percent)}% електроенергії W1: ${"%.2f".format(results.w1)} МВт*год\n")
        output.append("За ${"%.0f".format(results.d1Percent)}% електроенергії W2: ${"%.2f".format(results.w2)} МВт*год\n\n")

        output.append("Сонячна станція отримує прибуток П1: ${"%.2f".format(results.p1)} тис. грн\n")
        output.append("Сонячна станція виплачує штраф Ш1: ${"%.2f".format(results.sh1)} тис. грн\n")
        output.append("Збиток: ${"%.2f".format(results.loss)} тис. грн\n\n")

        output.append("Після вдосконалення системи:\n")
        output.append("Частка енергії, що генерується без небалансів: ${"%.0f".format(results.deltaW2Percent)}%\n")
        output.append("За ${"%.0f".format(results.deltaW2Percent)}% електроенергії W3: ${"%.2f".format(results.w3)} МВт*год\n")
        output.append("За ${"%.0f".format(results.d2Percent)}% електроенергії W4: ${"%.2f".format(results.w4)} МВт*год\n\n")

        output.append("Сонячна станція отримує прибуток П2: ${"%.2f".format(results.p2)} тис. грн\n")
        output.append("Сонячна станція виплачує штраф Ш2: ${"%.2f".format(results.sh2)} тис. грн\n")
        output.append("Прибуток: ${"%.2f".format(results.profit)} тис. грн")

        return output.toString()
    }
}