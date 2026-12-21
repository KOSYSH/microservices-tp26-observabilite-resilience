package com.example.bookservice.service;

import java.util.List;
import com.example.bookservice.domain.Book;
import com.example.bookservice.repo.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    private final BookRepository books;
    private final PricingClient pricing;

    public BookService(BookRepository books, PricingClient pricing) {
        this.books = books;
        this.pricing = pricing;
    }

    public List<Book> all() {
        return books.findAll();
    }

    public Book create(String title, String author, Integer stock) {
        if (title == null || title.isBlank() || title.length() > 255
                || author == null || author.isBlank() || author.length() > 255
                || stock == null || stock < 0) {
            throw new IllegalArgumentException("Titre, auteur ou stock invalide");
        }

        try {
            return books.saveAndFlush(new Book(title.strip(), author.strip(), stock));
        } catch (DataIntegrityViolationException exception) {
            throw new IllegalArgumentException("Titre déjà existant", exception);
        }
    }

    @Transactional
    public BorrowResult borrow(long id) {
        Book book = books.findByIdForUpdate(id)
                .orElseThrow(() -> new IllegalArgumentException("Livre introuvable"));
        book.decrementStock();
        return new BorrowResult(book.getId(), book.getTitle(), book.getStock(), pricing.getPrice(id));
    }

    public record BorrowResult(long id, String title, int stockLeft, double price) {
    }
}
