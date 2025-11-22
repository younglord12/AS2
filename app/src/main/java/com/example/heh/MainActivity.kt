package com.example.heh


import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.heh.DynamicFragmentAdapter
import com.example.heh.SimpleFragment

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: DynamicFragmentAdapter
    private var counter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager: ViewPager2 = findViewById(R.id.viewPager)
        val buttonAdd: Button = findViewById(R.id.buttonAddFragment)

        adapter = DynamicFragmentAdapter(this)
        viewPager.adapter = adapter

        buttonAdd.setOnClickListener {
            val fragment = SimpleFragment("Фрагмент №$counter")
            adapter.addFragment(fragment)
            viewPager.setCurrentItem(adapter.itemCount - 1, true)
            counter++
        }
    }
}