package com.talento.ciclodevidadecomponentesandroid

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CounterFragment : Fragment() {

    private var counter = 0
    private var textViewFragmentCounter: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        counter = savedInstanceState?.getInt(MainActivity.KEY_COUNTER)
            ?: arguments?.getInt(MainActivity.KEY_COUNTER, 0)
            ?: 0
        Log.d(TAG, "onCreate: counter=$counter")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_counter, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        textViewFragmentCounter = view.findViewById(R.id.textViewFragmentCounter)
        textViewFragmentCounter?.text = counter.toString()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(MainActivity.KEY_COUNTER, counter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        textViewFragmentCounter = null
    }

    fun updateCounter(bundle: Bundle) {
        counter = bundle.getInt(MainActivity.KEY_COUNTER, 0)
        textViewFragmentCounter?.text = counter.toString()
        Log.d(TAG, "updateCounter: counter=$counter")
    }

    companion object {
        private const val TAG = "CounterFragment"

        fun newInstance(counter: Int): CounterFragment {
            return CounterFragment().apply {
                arguments = Bundle().apply {
                    putInt(MainActivity.KEY_COUNTER, counter)
                }
            }
        }
    }
}
