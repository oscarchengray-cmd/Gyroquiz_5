package com.example.gyroquiz_5

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class Quizviewmodel(application: Application): AndroidViewModel(application){
    var nowpage by mutableStateOf("home")
}