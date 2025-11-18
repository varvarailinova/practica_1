package com.example.simplenotes

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.simplenotes.databinding.ActivityMainBinding
import com.example.simplenotes.databinding.DialogAddNoteBinding
import kotlinx.coroutines.launch
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    private val database by lazy { NoteDatabase.getDatabase(this) }


    private val notesAdapter = NotesAdapter(
        onDeleteClick = { note -> deleteNote(note) }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        observeNotes()

        binding.fabAdd.setOnClickListener {
            showAddNoteDialog()
        }
    }


    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            adapter = notesAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }


    private fun observeNotes() {
        lifecycleScope.launch {

            database.noteDao().getAllNotes().collect { notesList ->

                notesAdapter.submitList(notesList)
            }
        }
    }


    private fun showAddNoteDialog() {

        val dialogBinding = DialogAddNoteBinding.inflate(layoutInflater)


        AlertDialog.Builder(this)
            .setTitle("Новая заметка")
            .setView(dialogBinding.root)
            .setPositiveButton("Добавить") { _, _ ->

                val title = dialogBinding.etTitle.text.toString()
                val content = dialogBinding.etContent.text.toString()


                if (title.isNotEmpty()) {

                    val newNote = Note(
                        title = title,
                        content = content,
                        timestamp = System.currentTimeMillis()
                    )

                    insertNote(newNote)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }


    private fun insertNote(note: Note) {
        lifecycleScope.launch {

            database.noteDao().insert(note)

        }
    }


    private fun deleteNote(note: Note) {
        lifecycleScope.launch {
            database.noteDao().delete(note)

        }
    }
}