package com.example.quickbites

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.captionBarPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickbites.ui.theme.QuickBitesTheme

class RegistrationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuickBitesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegistrationScreenBody(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RegistrationScreenBody(modifier: Modifier){
    val context = LocalContext.current
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Title()
        Logo()
        var emailState by remember { mutableStateOf("") }
        TextField(
            value = emailState,
            onValueChange = { emailState = it },
            placeholder = {Text("Type Email here...")},
            label = {Text("Enter Email")},
            modifier = Modifier.padding(20.dp).fillMaxWidth()
        )
        var passTxtState by remember { mutableStateOf("") }
        TextField(
            value = passTxtState,
            onValueChange = { passTxtState = it },
            placeholder = {Text("Type Password here...")},
            label = {Text("Enter Password")},
            modifier = Modifier.padding(20.dp).fillMaxWidth()
        )

        Button(modifier= Modifier
            .padding(start = 20.dp, end = 20.dp, top= 16.dp, bottom = 8.dp).fillMaxWidth() ,
            onClick = {
                showToast(context, "validate Email & Password login credentials")
            }) {
            Text("Login")
        }

        //buttons
        Row() {
            ParentButton("Sign Up", onClick ={
                showToast(context, "Open Sign Up Page")
            })
            ParentButton("Forgot Password", onClick={
                showToast(context, "Open Forget Password Page")
            })
        }
    }
}

fun showToast(context: android.content.Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}

@Composable
fun ParentButton(name: String, onClick: () -> Unit){
    Button(onClick = onClick) {
        Text(text = name)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    QuickBitesTheme {
        RegistrationScreenBody(Modifier)
    }
}

@Composable
fun Title(){
    Text(
        text= "Registration",
        fontSize = 30.sp,
        color = Color.Red,
        fontWeight = FontWeight.W700,
        modifier = Modifier.wrapContentSize().padding(20.dp).fillMaxWidth(),
        textAlign = TextAlign.Center
    )
}

@Composable
fun Logo(){
    Image(
        modifier = Modifier.size(200.dp).padding(20.dp),
        painter = painterResource(id = R.drawable.logo),
        contentDescription = null

    )
}
