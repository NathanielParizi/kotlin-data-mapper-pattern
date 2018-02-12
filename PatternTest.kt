object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val customer = Customer(7, "Ada")
        val row = CustomerMapper.save(customer)
        check(row == mapOf("customer_id" to "7", "display_name" to "Ada"))
        check(CustomerMapper.load(row) == customer)
        println("Tests passed")
    }
}
