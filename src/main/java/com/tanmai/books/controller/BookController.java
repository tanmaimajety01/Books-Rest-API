package com.tanmai.books.controller;

import com.tanmai.books.exception.BookNotFoundException;
import com.tanmai.books.model.Book;
import com.tanmai.books.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody Book book, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(errorsFrom(result));
        }
        book.setId(null); // always create a new row
        return ResponseEntity.status(HttpStatus.CREATED).body(bookRepository.save(book));
    }

    // get all
    @GetMapping
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    // get by id
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return findOrThrow(id);
    }

    // update
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Integer id,
                                        @Valid @RequestBody Book book, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(errorsFrom(result));
        }
        Book existingBook = findOrThrow(id);
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setQty(book.getQty());
        existingBook.setPrice(book.getPrice());
        return ResponseEntity.ok(bookRepository.save(existingBook));
    }

    @DeleteMapping("/{id}")
    public String deleteBookById(@PathVariable Integer id) {
        bookRepository.delete(findOrThrow(id));
        return "book deleted";
    }

    // search by title
    @GetMapping("/search")
    public List<Book> searchBookByTitle(@RequestParam String title) {
        return bookRepository.findByTitle(title);
    }

    // search by filter
    @GetMapping("/search/contains")
    public List<Book> findAllByTitleContaining(@RequestParam String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    // pagination
    @GetMapping("/pagination")
    public Page<Book> getBooks(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "3") int size) {
        return bookRepository.findAll(PageRequest.of(page, size));
    }

    private Book findOrThrow(Integer id) {
        return bookRepository.findById(id).orElseThrow(() ->
                new BookNotFoundException("Book not found with id " + id));
    }

    private Map<String, String> errorsFrom(BindingResult result) {
        Map<String, String> errors = new HashMap<>();
        result.getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return errors;
    }
}
