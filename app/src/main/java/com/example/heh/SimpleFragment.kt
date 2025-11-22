package com.example.heh

import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.example.heh.R
import androidx.fragment.app.Fragment

class SimpleFragment(private val text: String) : Fragment(R.layout.fragment_simple) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tv: TextView = view.findViewById(R.id.textView)
        tv.text = text
    }
}