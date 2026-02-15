package com.example.lib

class ProductInventory {
    private val inventory: MutableMap<String, Int> = mutableMapOf()

    fun addProduct(name: String, quantity: Int) {
        inventory[name] = (inventory[name] ?: 0) + quantity
        println("$quantity $name(er) tilføjet.")
    }

    fun removeProduct(name: String, quantity: Int) {
        val currentInventory = inventory[name] ?: 0
        if (currentInventory == 0) {
            println("$name findes ikke i inventaret.")
            return
        }

        if (quantity >= currentInventory) {
            inventory.remove(name)
            println("$name fjernet fra inventaret.")
        } else {
            inventory[name] = currentInventory - quantity
            println("$quantity $name(er) fjernet.")
        }
    }

    fun showInventory() {
            println("Nuværende inventar:")
            for ((name, quantity) in inventory) {
                println("$name: $quantity")
            }
    }
}

fun main() {
    val inventory = ProductInventory()
    inventory.addProduct("Æble", 10)
    inventory.addProduct("Banan", 5)
    inventory.removeProduct("Æble", 3)
    inventory.showInventory()
}