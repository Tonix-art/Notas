package com.example.notas

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity(){

    private lateinit var notesRecyclerView: RecyclerView
    private val notesList = mutableListOf<Note>()
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Initialize RecyclerView
        notesRecyclerView = findViewById(R.id.notesRecyclerView)

        // 2. Set the LayoutManager
        notesRecyclerView.layoutManager = LinearLayoutManager(this)

        // 3. Initialize Adapter and set it to RecyclerView
        noteAdapter = NoteAdapter(notesList)
        notesRecyclerView.adapter = noteAdapter

        // 4. Add some sample data
        addSampleNotes()
    }

    private fun addSampleNotes() {
        notesList.add(Note(1, "Bienvenida", "Hola, esta es tu primera nota."))
        notesList.add(Note(2, "Recordatorio", "No te olvides de comprar leche."))
        noteAdapter.notifyDataSetChanged()
    }
}