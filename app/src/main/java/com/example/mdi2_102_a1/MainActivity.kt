package com.example.mdi2_102_a1

import android.os.Bundle
import androidx.compose.material3.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.material3.Button
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mdi2_102_a1.ui.theme.MDI2102A1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UserProfileScreen()

            //Challenge 1
//            Counter(
//                modifier = Modifier.padding(170.dp)
//            )
        }
    }
}

@Composable
fun UserProfileScreen(){
    var fullName by remember { mutableStateOf("Eduardo Flores") }
    val birthDate: String = "2004/12/02"
    //Challenge 3
    var age by remember{mutableIntStateOf(21)}
    var address by remember {mutableStateOf("Tecate, B.C")}
    var username by remember{mutableStateOf("Lalo")}
    var like by remember{mutableIntStateOf(0)}
    val isVerified: Boolean = true

    Surface {
        ProfileContent(
            fullName,
            age,
            birthDate,
            address,
            username,
            isVerified,
            likesCount = like,
            //Challenge 4
            onLike = {like++},
            onChangeUsername = {username="Lalo123"}
        )
    }
}

@Composable
fun ProfileContent(
    fullName: String,
    age: Int,
    birthDate: String,
    address: String,
    username: String,
    isVerified: Boolean,
    likesCount: Int,
    onLike: () -> Unit,
    onChangeUsername: () -> Unit
){
    Text(text = "User Profile")
    Text(text = "User name: $fullName")
    Text(text = "Age: $age")
}

// Challenge 1
@Composable
fun Counter(modifier:Modifier = Modifier){
    var count:Int = 0
    Text(
        text = "Count: $count",
        modifier = modifier
    )
}

//@Preview(showBackground = true)
//@Composable
