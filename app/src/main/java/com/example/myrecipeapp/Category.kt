package com.example.myrecipeapp

data class Category(
    val idCategory:String,
    val strCategory:String,
    val strCategoryThumb:String,
    val strCategoryDescription:String
)

data class CategoriesResponse(val categories:List<Category>)


//idCategory": "6",
//"strCategory": "Pasta",
//"strCategoryThumb": "https://www.themealdb.com/images/category/pasta.png",
//"strCategoryDescription"
