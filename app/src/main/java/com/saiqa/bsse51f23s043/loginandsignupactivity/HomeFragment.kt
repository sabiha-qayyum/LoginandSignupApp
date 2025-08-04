package com.saiqa.bsse51f23s043.loginandsignupactivity

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class HomeFragment : Fragment() {
private lateinit var recyclerView: RecyclerView
private  lateinit var itemAdapter: ItemAdapter
private  var itemlist=ArrayList<Item>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view= inflater.inflate(R.layout.fragment_home, container, false)
        recyclerView = view.findViewById(R.id.recyclerView)
        val addButton: Button = view.findViewById(R.id.addButton)
        val titleInput: EditText = view.findViewById(R.id.titleInput)
        val descInput: EditText = view.findViewById(R.id.descInput)
        recyclerView.layoutManager=LinearLayoutManager(requireContext())
        itemlist.add(Item("Pizza","Delicious chheze pizza"))
        itemlist.add(Item("Burger", "Juicy beef burger"))
        itemlist.add(Item("Fries", "Crispy golden fries"))
        itemlist.add(Item("Pasta", "Italian white sauce pasta"))
        itemAdapter=ItemAdapter(itemlist)
        recyclerView.adapter=itemAdapter
        addButton.setOnClickListener {
            val title = titleInput.text.toString().trim()
            val desc = descInput.text.toString().trim()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                itemlist.add(Item(title, desc))
                itemAdapter.notifyItemInserted(itemlist.size - 1)
                titleInput.text.clear()
                descInput.text.clear()
            }
        }
        return view
    }




}