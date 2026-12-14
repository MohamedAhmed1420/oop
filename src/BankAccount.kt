class BankAccount(var accountID: String, var balance: Double = 0.0) {
    init {
        println("Account $accountID created with balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }

    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount -> New balance: $balance")}
    }

}