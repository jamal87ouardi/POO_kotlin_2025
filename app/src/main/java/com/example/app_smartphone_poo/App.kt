package com.example.app_smartphone_poo



data class Smartphon (
    val type : String,
    val prix : Double,
    val id_smart : Int
)

data class Customer (
    val id : Int,
    val estfidele : Boolean
)

data class Comand (
    val id : Int,
    val nbr_smart : Int,
    val client : Customer,
    val smartphone : Smartphon
) {
    fun calculerPrixTotal() : Double {
        var total = nbr_smart * smartphone.prix

        if(client.estfidele == true) {
            total = total - 500
        }
        return total
    }

}

fun main() {
    val cl1 = Customer(13, true)
    val sm1 = Smartphon("sk",2500.0, 23)  // Objet
    val com1 = Comand(10, 5, cl1, sm1 )

    val total = com1.calculerPrixTotal()
    println(total)




}