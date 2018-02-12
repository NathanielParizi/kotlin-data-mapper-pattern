data class Customer(val id: Int, val name: String)

object CustomerMapper {
    fun load(row: Map<String, String>) =
        Customer(row.getValue("customer_id").toInt(), row.getValue("display_name"))

    fun save(customer: Customer) = mapOf(
        "customer_id" to customer.id.toString(),
        "display_name" to customer.name
    )
}

fun main() {
    println(CustomerMapper.load(CustomerMapper.save(Customer(7, "Ada"))).name)
}
