package com.talento.ciclodevidadecomponentesandroid

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var textViewCounter: TextView
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContentView(R.layout.activity_main)

        textViewCounter = findViewById(R.id.textViewCounter)
        val buttonIncrement: Button = findViewById(R.id.buttonIncrement)
        val buttonDecrement: Button = findViewById(R.id.buttonDecrement)

        counter = savedInstanceState?.getInt(KEY_COUNTER, 0) ?: 0

        if (supportFragmentManager.findFragmentByTag(FRAGMENT_TAG) == null) {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.fragmentContainer,
                    CounterFragment.newInstance(counter),
                    FRAGMENT_TAG
                )
                .commit()
        }

        buttonIncrement.setOnClickListener {
            counter++
            updateCounterInUI()
        }

        buttonDecrement.setOnClickListener {
            counter--
            updateCounterInUI()
        }

        updateCounterInUI()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_COUNTER, counter)
        Log.d(TAG, "onSaveInstanceState: counter=$counter")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        counter = savedInstanceState.getInt(KEY_COUNTER, 0)
        Log.d(TAG, "onRestoreInstanceState: counter=$counter")
        updateCounterInUI()
    }

    private fun updateCounterInUI() {
        textViewCounter.text = counter.toString()
        Log.d(TAG, "Counter updated: $counter")

        val bundle = Bundle().apply {
            putInt(KEY_COUNTER, counter)
        }
        val fragment = supportFragmentManager.findFragmentByTag(FRAGMENT_TAG) as? CounterFragment
        fragment?.updateCounter(bundle)
    }

    companion object {
        private const val TAG = "MainActivity"
        private const val FRAGMENT_TAG = "counter_fragment"
        const val KEY_COUNTER = "counter_value"
    }
}
