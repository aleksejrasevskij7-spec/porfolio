private fun report(label: String, ok: Boolean) {
    println(if (ok) "OK $label" else "Проверить $label")
}

fun runChecks() {
    val a = catalog[0]
    val b = catalog[1]
    val c = catalog[2]
    report("A1", CartItem(b).quantity == 1 && b.description == null &&
        a.id == 1 && a.price == 250 && c.id == 3)
    report("A2", card(a) == "Блокнот | 250 руб. | В клетку" &&
        card(b) == "Ручка | 80 руб. | Нет описания" &&
        card(c) == "Папка | 150 руб. | Нет описания" &&
        card(a.copy(description = "  Текст ")) == "Блокнот | 250 руб. | Текст")
    report("A3", lineTotal(CartItem(a, 2)) == 500 && lineTotal(CartItem(b)) == 80)
    report("B1", affordableNames(catalog, 150) == listOf("Ручка", "Папка") &&
        affordableNames(catalog, 79).isEmpty())
    val cart = mutableListOf<CartItem>()
    add(cart, a)
    add(cart, b)
    add(cart, a.copy(name = "Другое название"))
    report("B2", cart.size == 2 && cart.find { it.product.id == 1 }?.quantity == 2 &&
        total(cart) == 580 && total(emptyList()) == 0)
    val test = mutableListOf(CartItem(a, 2), CartItem(b))
    val valid = !changeQuantity(test, 99, 2) && !changeQuantity(test, 1, -1) &&
        total(test) == 580 && changeQuantity(test, 2, 3) && unitCount(test) == 5 &&
        total(test) == 740 && changeQuantity(test, 1, 0) && test.size == 1 &&
        total(test) == 240
    clearCart(test)
    report("B3", valid && test.isEmpty() && unitCount(test) == 0)
    report("C1 (бонус)", search(catalog, " РУЧ ") == listOf(b) &&
        search(catalog, " ").isEmpty() && search(catalog, "чай").isEmpty())
    report("C2 (бонус)", payable(listOf(CartItem(a, 2), CartItem(b))) == 522 &&
        payable(listOf(CartItem(a, 2))) == 500 && payable(emptyList()) == 0 &&
        payable(listOf(CartItem(Product(4, "Ластик", 33), 3))) == 90)
}
