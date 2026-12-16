data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val description: String? = null
)

data class CartItem(val product: Product, var quantity: Int = 1)
