package com.example.mdi2_102_a1

import android.os.Bundle
import androidx.compose.material3.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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

// Challenge 4 Session 2
fun getAgeGroup(age:Int):String{
    return when{
        age<13 -> "Child"
        age in 13..17 -> "Teenager"
        age in 18..59 -> "Adult"
        else -> "Senior"
    }
}

//Challenge 5 Session 2
fun addFriend(friendList: MutableList<String>, newFriend:String){
    if(!friendList.contains(newFriend)){
        friendList.add(newFriend)
    }
}

//Challenge 6 Session 2
fun removeFriend(friendList: MutableList<String>,friendName:String){
    friendList.remove(friendName)
}

@Composable
fun UserProfileScreen(){
    var fullName by remember { mutableStateOf("Eduardo Flores") }
    val birthDate: String = "2004/12/02"
    //Challenge 3
    var age by remember{mutableIntStateOf(21)}
    var address by remember {mutableStateOf("Tecate, B.C")}
    var username by remember{mutableStateOf("@Lalo_123")}
    var like by remember{mutableIntStateOf(0)}
    val isVerified: Boolean = true
    //Session 2
    val ageGroup = getAgeGroup(age)
    val friends = remember{ mutableStateListOf("Pedro","Christian","Dali","Joshua","Erick") }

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
            onChangeUsername = {username="@Lalo_654"},
            //Session 2
            ageGroup,
            friends = friends,
            onAddFriend = {addFriend(friends,"Carolina")},
            onRemoveFriend = {removeFriend(friends,"Pedro")}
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
    onChangeUsername: () -> Unit,
    ageGroup: String,
    friends: List<String>,
    onAddFriend: ()->Unit,
    onRemoveFriend: ()->Unit
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "User Profile",
            modifier = Modifier.padding(30.dp))
        Text(text = "Name: $fullName",
            modifier = Modifier.padding(5.dp))

        //Challenge 1 Session 2 (Complete missing variables)
        //Challenge 2 Session 2 (Add DP)
        Text(text = "Age: $age",
            modifier = Modifier.padding(5.dp))
        Text(text = "Birthday: $birthDate",
            modifier = Modifier.padding(5.dp))
        Text(text = "Address: $address",
            modifier = Modifier.padding(5.dp))
        Text(text = "Username: $username",
            modifier = Modifier.padding(5.dp))
        Text(text = "Likes: $likesCount",
            modifier = Modifier.padding(5.dp))
        Text(text = "Verified: ${if (isVerified) "Yes" else "No"}",
            modifier = Modifier.padding(5.dp))
        Text(text = "Age group: $ageGroup",
            modifier = Modifier.padding(5.dp))
        Text(text = "Friends: ${friends.size}",
            modifier = Modifier.padding(5.dp))
        friends.forEach{
            Text(it,
                modifier = Modifier.padding(5.dp))
        }
        Row() {
            Button(onClick = onLike) {
                Text("Like")
            }
            //Challenge 3 Session 2 (Button for onChangeUsername)
            Button(onClick = onChangeUsername){
                Text("Change Username")
            }
        }
        Row() {
            Button(onClick = onRemoveFriend){
                Text("Remove Friend",
                    modifier = Modifier.padding(2.dp))
            }
            Button(onClick = onAddFriend){
                Text("Add Friend",
                    modifier = Modifier.padding(2.dp))
            }
        }
    }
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

@Preview(showBackground = true)
@Composable
fun PreviewUserProfile(){
    UserProfileScreen()
}