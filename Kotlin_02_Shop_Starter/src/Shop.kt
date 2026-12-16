fun card(product: Product): String {
    val description = product.description?.trim()
    val descriptionText = if (description.isNullOrEmpty()) "Нет описания" else description
    return "${product.name} | ${product.price} руб. | $descriptionText"
}

fun lineTotal(item: CartItem): Int {
    return item.product.price * item.quantity
}

fun affordableNames(products: List<Product>, limit: Int): List<String> {
    return products
        .filter { it.price <= limit }
        .map { it.name }
}

fun add(cart: MutableList<CartItem>, product: Product) {
    val existing = cart.find { it.product.id == product.id }
    if (existing != null) {
        existing.quantity++
    } else {
        cart.add(CartItem(product))
    }
}

fun total(cart: List<CartItem>): Int {
    return cart.sumOf { lineTotal(it) }
}

fun changeQuantity(cart: MutableList<CartItem>, id: Int, quantity: Int): Boolean {
    if (quantity < 0) return false
    val existing = cart.find { it.product.id == id } ?: return false
    if (quantity == 0) {
        cart.remove(existing)
    } else {
        existing.quantity = quantity
    }
    return true
}

fun unitCount(cart: List<CartItem>): Int {
    return cart.sumOf { it.quantity }
}

fun clearCart(cart: MutableList<CartItem>) {
    cart.clear()
}

fun search(products: List<Product>, query: String): List<Product> {
    val trimmed = query.trim()
    if (trimmed.isEmpty()) return emptyList()
    return products.filter { it.name.contains(trimmed, ignoreCase = true) }
}

fun payable(cart: List<CartItem>): Int {
    val sum = total(cart)
    val count = unitCount(cart)
    if (count >= 3) {
        val discount = sum * 10 / 100
        return sum - discount
    }
    return sum
}
