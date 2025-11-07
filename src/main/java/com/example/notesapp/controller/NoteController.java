package com.example.notesapp.controller;

import com.example.notesapp.model.Note;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final List<Note> notes = new ArrayList<>();

    @GetMapping
    public String listNotes(Model model) {
        model.addAttribute("notes", notes);
        return "index";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("note", new Note());
        return "add-note";
    }

    @PostMapping("/add")
    public String addNote(@ModelAttribute("note") Note note) {
        notes.add(note);
        return "redirect:/notes";
    }

    @GetMapping("/delete/{index}")
    public String deleteNote(@PathVariable int index) {
        if(index >= 0 && index < notes.size()) notes.remove(index);
        return "redirect:/notes";
    }
}
