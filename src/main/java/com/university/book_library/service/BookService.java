package com.university.book_library.service;

import com.university.book_library.model.Book;

import java.util.List;

public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    void deleteBook(Long id);
}
