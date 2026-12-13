package com.example.arrayadapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter

class PeopleAdapter(context: Context, people: List<String>) :
    ArrayAdapter<String>(context, R.layout.item_person, people) {

    var selectedPosition = AdapterView.INVALID_POSITION

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return super.getView(position, convertView, parent).apply {
            isActivated = position == selectedPosition
        }
    }
}
