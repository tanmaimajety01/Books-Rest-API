package com.tanmai.books;

import com.tanmai.books.model.Book;
import com.tanmai.books.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final BookRepository repository;

    public DataLoader(BookRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        add("The Lantern of Nellore", "Anika Rao", 12, 349.0);
        add("Monsoon Algorithms", "Dev Kiran", 7, 499.0);
        add("The Paper Lighthouse", "Meera Sastry", 5, 299.0);
        add("Seven Clocks in Amaravati", "Rohan Varma", 9, 425.0);
        add("A Garden of Small Errors", "Ishita Menon", 4, 275.0);
    }

    private void add(String title, String author, int qty, double price) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setQty(qty);
        book.setPrice(price);
        repository.save(book);
    }
}
