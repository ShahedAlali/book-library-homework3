package com.university.book_library.repository;

import com.university.book_library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idSequence = new AtomicLong(0);

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public Book save(Book book) {
        book.setId(idSequence.incrementAndGet());
        books.add(book);
        return book;
    }

    @Override
    public boolean deleteById(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}
