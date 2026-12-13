package com.example.arrayadapter

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.widget.AdapterView
import android.widget.Button
import android.widget.ListView

class MainActivity : Activity() {
    private lateinit var people: ArrayList<String>
    private lateinit var adapter: PeopleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val screen = findViewById<View>(R.id.screen)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            screen.setOnApplyWindowInsetsListener { view, insets ->
                val bars = insets.getInsets(
                    WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout()
                )
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
                insets
            }
        }

        val names = resources.getStringArray(R.array.people)
        people = savedInstanceState?.getStringArrayList("people")
            ?: ArrayList(names.toList().shuffled().take(20))

        adapter = PeopleAdapter(this, people)
        adapter.selectedPosition = savedInstanceState?.getInt("selectedPosition")
            ?: AdapterView.INVALID_POSITION

        val list = findViewById<ListView>(R.id.people_list)
        list.adapter = adapter
        list.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            adapter.selectedPosition = position
            adapter.notifyDataSetChanged()
        }

        findViewById<Button>(R.id.add_person).setOnClickListener {
            val available = names.filterNot { it in people }
            people.add(if (available.isEmpty()) names.random() else available.random())
            adapter.notifyDataSetChanged()
            list.smoothScrollToPosition(people.lastIndex)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putStringArrayList("people", people)
        outState.putInt("selectedPosition", adapter.selectedPosition)
        super.onSaveInstanceState(outState)
    }
}
