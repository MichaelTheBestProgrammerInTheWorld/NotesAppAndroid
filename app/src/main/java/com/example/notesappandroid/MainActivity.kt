package com.example.notesappandroid

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.activity.compose.setContent
import com.example.notesappandroid.ui.screens.MainScreen
import com.example.notesappandroid.ui.theme.NotesAppAndroidTheme

class MainActivity : AppCompatActivity() {

    private val noteViewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotesAppAndroidTheme {
                MainScreen(
                    viewModel = noteViewModel,
                    onNoteClick = { note ->
                        val intent = Intent(this, AddEditNoteActivity::class.java).apply {
                            putExtra(AddEditNoteActivity.EXTRA_ID, note.id)
                            putExtra(AddEditNoteActivity.EXTRA_TITLE, note.title)
                            putExtra(AddEditNoteActivity.EXTRA_DESCRIPTION, note.description)
                        }
                        startActivity(intent)
                    },
                    onAddNoteClick = {
                        val intent = Intent(this, AddEditNoteActivity::class.java)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}
