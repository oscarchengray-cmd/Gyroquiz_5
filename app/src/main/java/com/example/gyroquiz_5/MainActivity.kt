package com.example.gyroquiz_5

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.example.gyroquiz_5.ui.theme.Gyroquiz_5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Gyroquiz_5Theme {
                val viewmodel: Quizviewmodel by viewModels()
                mainpage(viewmodel)
            }
        }
    }
}
@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun mainpage(viewModel: Quizviewmodel){
    val context = LocalContext.current
    val sensorManager= remember{context.getSystemService(Context.SENSOR_SERVICE) as SensorManager}
    var gyrox by remember { mutableFloatStateOf(0f) }
    var gyroy by remember { mutableFloatStateOf(0f) }
    var timestamp by remember { mutableLongStateOf(0L) }
    var isinit by remember { mutableStateOf(false) }
    DisposableEffect(Unit) {
        val sensor =sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val listener=object : SensorEventListener{
            override fun onSensorChanged(event: SensorEvent?) {
                if(event==null) return
                if (timestamp!=0L){
                    val dt = (event.timestamp-timestamp)*1.0e-9f
                    gyroy+=event.values[0]*dt
                    gyrox+=event.values[1]*dt
                }
                timestamp=event.timestamp
                if (!isinit&&timestamp!=0L) isinit=true
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        sensorManager.registerListener(listener,sensor, SensorManager.SENSOR_DELAY_GAME)
        onDispose { sensorManager.unregisterListener(listener) }
    }
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val density= LocalDensity.current
        when(viewModel.nowpage){
            "home"->home(viewModel)
        }
    }
}