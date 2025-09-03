package com.example.leksjon2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView

class ChangeFlagActivity : Activity() {
    private var flagValue : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_flag)
    }
    fun onClickEndFlagChangeAct(v: View?) {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
    fun onClickEndreFlagg(v: View?) {
        val currentImageIsUK: Boolean = flagValue == R.drawable.uk
        flagValue = if (currentImageIsUK) R.drawable.norway else R.drawable.uk
        (findViewById<View>(R.id.imageView) as
                ImageView).setImageResource(flagValue)
    }



}
