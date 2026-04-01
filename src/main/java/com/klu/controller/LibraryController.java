package com.klu.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.klu.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // GET - Returns a welcome string
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // GET - Returns an integer
    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }

    // GET - Returns a double
    @GetMapping("/price")
    public double bookPrice() {
        return 499.99;
    }

    // GET - Returns a List of Strings
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("Java Programming", "Spring Boot Guide", "Data Structures");
    }

    // GET - PathVariable example
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book with ID: " + id;
    }

    // GET - RequestParam example
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // GET - PathVariable with String
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by Author: " + name;
    }

    // POST - Add a Book object using @RequestBody
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // GET - View all added books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}