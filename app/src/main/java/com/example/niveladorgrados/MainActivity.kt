package com.example.niveladorgrados

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast


class MainActivity : AppCompatActivity(), SensorEventListener {

    private var sensorManager: SensorManager? = null
    private var sensor: Sensor? = null

    private lateinit var burbuja: ImageView
    private lateinit var tvGradosX: TextView
    private lateinit var tvGradosY: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        burbuja = findViewById(R.id.burbuja)
        tvGradosX = findViewById(R.id.tvGradosX)
        tvGradosY = findViewById(R.id.tvGradosY)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        sensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        if (sensor == null) {
            Toast.makeText(this, "Tu dispositivo no tiene acelerómetro", Toast.LENGTH_LONG).show()
        }
    }

    override fun onResume() {
        super.onResume()
        sensorManager?.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI)
    }

    override fun onPause() {
        super.onPause()
        sensorManager?.unregisterListener(this)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onSensorChanged(event: SensorEvent) {
        val values = event.values

        // Ejes del acelerómetro:
        val x = values[0]
        val y = values[1]
        val z = values[2]

        // Cuando el celular está apoyado sobre su lado izquierdo,
        // usamos Y (adelante/atrás) y Z (altura respecto al suelo)
        val gradosFrente = Math.round(y * 9).toInt()
        val gradosSuelo = Math.round(z * 9).toInt()

        tvGradosX.text = "Inclinación Frente/Atrás: $gradosFrente°"
        tvGradosY.text = "Inclinación respecto al Suelo: $gradosSuelo°"

        // Movimiento de burbuja basado en Y y Z (ajustado manualmente)
        val maxMove = 200
        var posX = (y * 20).toInt()
        if (posX < -maxMove) posX = -maxMove
        if (posX > maxMove) posX = maxMove

        var posY = (-z * 20).toInt()
        if (posY < -maxMove) posY = -maxMove
        if (posY > maxMove) posY = maxMove

        burbuja.setTranslationX(posX.toFloat())
        burbuja.setTranslationY(posY.toFloat())
    }


}
