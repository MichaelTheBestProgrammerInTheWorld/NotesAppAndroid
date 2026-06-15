package com.example.notesappandroid

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import com.example.notesappandroid.ui.screens.AddEditNoteScreen
import com.example.notesappandroid.ui.theme.NotesAppAndroidTheme

class AddEditNoteActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "com.example.notesappandroid.EXTRA_ID"
        const val EXTRA_TITLE = "com.example.notesappandroid.EXTRA_TITLE"
        const val EXTRA_DESCRIPTION = "com.example.notesappandroid.EXTRA_DESCRIPTION"
    }

    private val noteViewModel: NoteViewModel by viewModels()
    private var noteId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        noteId = intent.getIntExtra(EXTRA_ID, -1)
        val initialTitle = intent.getStringExtra(EXTRA_TITLE) ?: ""
        val initialDescription = intent.getStringExtra(EXTRA_DESCRIPTION) ?: ""
        val screenTitle = if (noteId != -1) "Edit Note" else "Add Note"

        setContent {
            NotesAppAndroidTheme {
                AddEditNoteScreen(
                    initialTitle = initialTitle,
                    initialDescription = initialDescription,
                    screenTitle = screenTitle,
                    onSave = { title, description ->
                        saveNote(title, description)
                    },
                    onBack = { finish() }
                )
            }
        }
    }

    private fun saveNote(title: String, description: String) {
        if (title.isBlank() || description.isBlank()) {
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
