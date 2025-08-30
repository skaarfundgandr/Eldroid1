package com.jm.myseekbar

import android.graphics.Color
import android.os.Bundle
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), SeekBar.OnSeekBarChangeListener {
    // Properties
    lateinit var redBar: SeekBar
    lateinit var greenBar: SeekBar
    lateinit var blueBar: SeekBar
    lateinit var colorView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        /// Initialize the properties here
        redBar = findViewById<SeekBar>(R.id.seekBar1)
        greenBar = findViewById<SeekBar>(R.id.seekBar2)
        blueBar = findViewById<SeekBar>(R.id.seekBar3)
        //
        colorView = findViewById<TextView>(R.id.textView4)
        // Assign an event listener to the seekbars
        redBar.setOnSeekBarChangeListener(this)
        greenBar.setOnSeekBarChangeListener(this)
        blueBar.setOnSeekBarChangeListener(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onProgressChanged(
        seekBar: SeekBar?,
        progress: Int,
        fromUser: Boolean
    ) {
        var redColor: Int = redBar.progress
        var greenColor: Int = greenBar.progress
        var blueColor: Int = blueBar.progress

        colorView.setBackgroundColor(Color.rgb(redColor, greenColor, blueColor))
        var colorValue: String = String.format("#%02X%02X%02X", redColor, greenColor, blueColor)
        colorView.setText(colorValue)
        colorView.setTextColor(Color.rgb(255 - redColor, 255 - greenColor, 255 - blueColor))
    }

    override fun onStartTrackingTouch(seekBar: SeekBar?) {
        //TODO("Not yet implemented")
    }

    override fun onStopTrackingTouch(seekBar: SeekBar?) {
        //TODO("Not yet implemented")
    }
}