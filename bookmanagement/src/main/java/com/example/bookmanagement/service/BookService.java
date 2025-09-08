package com.example.bookmanagement.service;

import com.example.bookmanagement.dto.BookDto;

import java.util.List;

public interface BookService {
    BookDto createBook(BookDto dto);
    BookDto getBookById(Long id);
    List<BookDto> getAllBooks();
    BookDto updateBook(Long id, BookDto dto);
    void deleteBook(Long id);
}
