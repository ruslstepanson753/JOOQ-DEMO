package com.stepanov.controller;

import com.stepanov.repository.AuthorRepository;
import com.stepanov.jooq.generated.public_.tables.records.AuthorRecord;
import com.stepanov.dto.AuthorDTO;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorRepository authorRepository;

    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @GetMapping("/all")
    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(authorRecord -> new AuthorDTO(
                        authorRecord.getId(),
                        authorRecord.getFirstName(),
                        authorRecord.getLastName()
                ))
                .collect(Collectors.toList());
    }

    @GetMapping
    public ResponseEntity<AuthorDTO> getAuthorById(@RequestParam int id) {
        AuthorRecord authorRecord = authorRepository.findById(id).get();
        if (authorRecord == null) {
            return ResponseEntity.notFound().build();
        }
        AuthorDTO authorDTO = new AuthorDTO(
                authorRecord.getId(),
                authorRecord.getFirstName(),
                authorRecord.getLastName()
        );
        return ResponseEntity.ok(authorDTO);
    }

    @PostMapping
    public ResponseEntity<String> addAuthor(
            @RequestParam String firstName,
            @RequestParam String lastName
    ) {
        try {
            authorRepository.insertAuthor(firstName, lastName);
            return ResponseEntity.ok("Author added successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error adding author: " + e.getMessage());
        }
    }

    @PutMapping
    public ResponseEntity<String> updateAuthor(
            @RequestParam int id,
            @RequestParam String firstName,
            @RequestParam String lastName
    ) {
        try {
            int updated = authorRepository.updateAuthor(id, firstName, lastName);
            if (updated == 0) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok("Author updated successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating author: " + e.getMessage());
        }
    }

    @DeleteMapping
    public ResponseEntity<String> deleteAuthor(@RequestParam int id) {
        try {
            int deleted = authorRepository.deleteAuthor(id);
            if (deleted == 0) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok("Author deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting author: " + e.getMessage());
        }
    }
}