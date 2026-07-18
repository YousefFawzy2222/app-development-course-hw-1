package com.example.quickbites

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.quickbites.ui.theme.QuickBitesTheme

const val vatPerc = 14

// String activityName
// activityName = "Home Activity" -
//title.setText(activityName) -> if null -> NullPointerException
var activityName: String = "Home" //-> val is smart with dataTypes, can't be assigned after first assignation
//Kotlin has a feature which is null safety -> u can't intialize a variable without giving it a value in Kotlin
// Like that: val activityName: String
// var can be reassigned
var var1 = 1.1
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        var1 = 2.0
        enableEdgeToEdge()
        chageTitleName()
        setContent {
            QuickBitesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val context = LocalContext
                    Greeting(
                        name = getFoodItem().name,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun QuickBites(){ //Composable function starts with capital
    Text(getFoodItem().name) // u can't call Text() without the function being @Composable

    
}


/*Java Function
* public String getTitleName(){
*   return "Home'
* }
* */

//Kotlin Function -. all function need to return something called unit
fun getTitle() = 2 // -> function that returns int

//fun getTitileName(): String{ //-> return type
//    return "Home"
//}
//
//fun getTitileName(name:String): String{
//    return name
//}
private fun getTitleName() = R.string.login


private fun chageTitleName(){
    activityName = "Changed to Login"

}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier.wrapContentSize()
    )

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuickBitesTheme {
        Greeting("Android")
    }
}

fun getFoodItem() = FoodItem (1, "Checken Burger with Cheese", "Crispy", 50.0, true,
    Category.BURGER)