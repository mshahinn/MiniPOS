package com.example.minipos

data class MenuItem(val name: String, val price: Int, val category: String)

data class CartItem(val item: MenuItem, val quantity: Int)

fun cartTotal(items: List<CartItem>): Int {    var total = 0
    for( line in items){
        total = total + line.item.price * line.quantity
    }
    return total
}
