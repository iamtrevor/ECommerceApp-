package com.example.ecommerceapp.Screens.Home

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(){

    Scaffold(
        topBar = {MyTopAppBar()},
        bottomBar = {BottomNavigationBar()}
    ) {

    }
}