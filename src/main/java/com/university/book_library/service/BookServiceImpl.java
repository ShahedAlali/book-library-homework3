package com.university.book_library.service;

import com.university.book_library.repository.BookRepository;
import org.springframework.stereotype.Service;
import com.university.book_library.model.Book;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("author must not be blank");
        }
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        boolean deleted = bookRepository.deleteById(id);
        if (!deleted) {
            throw new NoSuchElementException("Book with id " + id + " was not found");
        }
    }
}
