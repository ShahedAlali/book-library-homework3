package com.university.book_library.repository;

import com.university.book_library.model.Book;

import java.util.List;

public interface BookRepository {

    List<Book> findAll();

    Book save(Book book);

    boolean deleteById(Long id);
}