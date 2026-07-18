package com.example.quickbites

data class FoodItem( // u don't need getters and setters for a kotlin class u just define the variables u want
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val isAvailable: Boolean,
    val category: Category = Category.PIZZA
    )
{
    val finalPrice = price * vatPerc

}
enum class Category{
    BURGER,
    PIZZA,
    SHAWERMA,
    SNACKS
}

public fun getItemName(foodItem: FoodItem){
    FoodItem(
        1, "asa", "asdadasdas", 50.0, true)

}