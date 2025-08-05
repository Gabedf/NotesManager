package com.develsolutions.notes.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.develsolutions.notes.Model.Note;

public interface NoteRepository extends JpaRepository <Note, Long> {

}
