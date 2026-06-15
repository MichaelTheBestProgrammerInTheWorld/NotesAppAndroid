package com.example.notesappandroid

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.notesappandroid.databinding.ActivityAddEditNoteBinding

class AddEditNoteActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "com.example.notesappandroid.EXTRA_ID"
        const val EXTRA_TITLE = "com.example.notesappandroid.EXTRA_TITLE"
        const val EXTRA_DESCRIPTION = "com.example.notesappandroid.EXTRA_DESCRIPTION"
    }

    private lateinit var binding: ActivityAddEditNoteBinding
    private val noteViewModel: NoteViewModel by viewModels()
    private var noteId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent.hasExtra(EXTRA_ID)) {
            title = "Edit Note"
            noteId = intent.getIntExtra(EXTRA_ID, -1)
            binding.editTextTitle.setText(intent.getStringExtra(EXTRA_TITLE))
            binding.editTextDescription.setText(intent.getStringExtra(EXTRA_DESCRIPTION))
        } else {
            title = "Add Note"
        }

        binding.buttonSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.editTextTitle.text.toString().trim()
        val description = binding.editTextDescription.text.toString().trim()

        if (title.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please insert a title and description", Toast.LENGTH_SHORT).show()
            return
        }

        val note = if (noteId != -1) {
            Note(id = noteId, title = title, description = description)
        } else {
            Note(title = title, description = description)
        }

        if (noteId != -1) {
            noteViewModel.update(note)
        } else {
            noteViewModel.insert(note)
        }

        finish()
    }
}