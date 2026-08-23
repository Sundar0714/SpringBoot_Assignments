package com.example.librarybookmanagement.controller;

import com.example.librarybookmanagement.model.Book;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    // Add Book
    @PostMapping
    public Book addBook(@Valid @RequestBody Book book) {
        books.add(book);
        return book;
    }

    // Get All Books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // Search Book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }

        return null;
    }

    // Update Availability
    @PatchMapping("/{id}/availability")
    public Book updateAvailability(
            @PathVariable int id,
            @RequestParam boolean available) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                book.setAvailable(available);
                return book;
            }
        }

        return null;
    }

    // Delete Book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                books.remove(book);
                return "Book deleted successfully";
            }
        }

        return "Book not found";
    }
}