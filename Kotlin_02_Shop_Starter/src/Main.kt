fun main() {
    val notebook = catalog[0]
    val pen = catalog[1]
    val sample = CartItem(notebook, 2)
    println(card(notebook))
    println(card(pen))
    println(card(catalog[2]))
    println("Два блокнота = ${lineTotal(sample)} руб.")
    println("До 150 включительно = ${affordableNames(catalog, 150)}")
    val cart = mutableListOf<CartItem>()
    add(cart, notebook)
    add(cart, pen)
    add(cart, notebook)
    println("Строк = ${cart.size}, штук = ${unitCount(cart)}, сумма = ${total(cart)}")
    println("Меняем количество ручек: ${changeQuantity(cart, 2, 3)}")
    println("Сумма = ${total(cart)}")
    println("Удаляем блокноты: ${changeQuantity(cart, 1, 0)}")
    println("Осталось = ${total(cart)}")
    clearCart(cart)
    println("После очистки = ${total(cart)}, строк = ${cart.size}")
    runChecks()
}
