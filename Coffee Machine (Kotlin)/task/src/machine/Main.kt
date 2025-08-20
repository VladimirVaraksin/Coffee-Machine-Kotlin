package machine

enum class Coffee(val water: Int, val milk: Int, val beans: Int, val cost: Int) {
    ESPRESSO(250, 0, 16, 4),
    LATTE(350, 75, 20, 7),
    CAPPUCCINO(200, 100, 12, 6)
}

class Machine (private var money: Int, private var water:Int, private var milk:Int, private var beans:Int, private var cups:Int) {
    /**
     * Subtracts the resources required for a given coffee from the machine's current resources.
     *
     * @param coffee The Coffee enum representing the type of coffee to make.
     * @return List<String> of missing supplies if there were not enough resources to make the coffee, null otherwise.
     */
    private fun makeCoffee(coffee: Coffee): List<String>? {
        val insufficientSupplies = mutableListOf<String>()

        if (this.water < coffee.water) {
            insufficientSupplies.add("water")
        }
        if (this.milk < coffee.milk) {
            insufficientSupplies.add("milk")
        }
        if (this.beans < coffee.beans) {
            insufficientSupplies.add("beans")
        }
        if (this.cups < 1) {
            insufficientSupplies.add("cups")
        }

        // Check if the list is empty. If so, all supplies are sufficient.
        if (insufficientSupplies.isEmpty()) {
            this.water -= coffee.water
            this.milk -= coffee.milk
            this.beans -= coffee.beans
            this.money += coffee.cost
            this.cups -= 1
            return null // Return null to indicate success
        } else {
            return insufficientSupplies // Return the list of missing supplies.
        }
    }

    private fun fillMachine(supplies: MutableMap<String, Int>) {
        if (!supplies.values.all { it >= 0 }) return
        this.water += supplies["water"]!!
        this.milk += supplies["milk"]!!
        this.beans += supplies["beans"]!!
        this.cups += supplies["cups"]!!
    }

    private fun displayMachine() {
        println("\nThe coffee machine has: ")
        println("${this.water} ml of water")
        println("${this.milk} ml of milk")
        println("${this.beans} g of coffee beans")
        println("${this.cups} disposable cups")
        println("$${this.money} of money")
    }

    private fun takeMoney(): Int {
        val currentAmount = this.money
        this.money = 0
        return currentAmount
    }

    fun handleInput(action:String) : Boolean {
        when (action) {
            "buy" -> {
                println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu")
                val choice = readln()
                if (choice == "back") return true

                val drink = Coffee.entries[choice.toInt() - 1]
                val response = makeCoffee(drink)
                if (response == null) {
                    println("I have enough resources, making you a coffee!")
                } else {
                    println("Sorry, not enough ${response.joinToString(", ")}!")
                }
            }
            "fill" -> {
                val supplies = mutableMapOf<String, Int>()

                println("\nWrite how many ml of water you want to add:")
                supplies["water"] = readln().toInt()

                println("Write how many ml of milk you want to add:")
                supplies["milk"] = readln().toInt()

                println("Write how many grams of beans you want to add:")
                supplies["beans"] = readln().toInt()

                println("Write how many disposable cups you want to add:")
                supplies["cups"] = readln().toInt()

                fillMachine(supplies)
            }
            "take" -> {
                println("\nI gave you $${takeMoney()}")
            }
            "remaining" -> displayMachine()
            "exit" -> return false
        }
        return true
    }
}

fun main() {
    val machine = Machine(550, 400, 540, 120, 9)
    var work = true
    while (work) {
        println("\nWrite action (buy, fill, take, remaining, exit): ")
        val action = readln()
        work = machine.handleInput(action)
    }
}
