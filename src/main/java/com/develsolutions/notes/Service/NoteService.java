package com.develsolutions.notes.Service;

import org.springframework.stereotype.Service;

import com.develsolutions.notes.Model.Note;
import com.develsolutions.notes.Repository.NoteRepository;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) { this.noteRepository = noteRepository; }
    
    public void createNote() {
        Note note = new Note();
        this.noteRepository.save(note);
    }
}   
