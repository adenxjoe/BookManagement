package com.example.bookmanagement.service;

import com.example.bookmanagement.dto.BookDto;
import com.example.bookmanagement.model.Book;
import com.example.bookmanagement.repository.BookRepository;
import com.example.bookmanagement.service.BookService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    private BookDto mapToDto(Book b) {
        if (b == null) return null;
        BookDto dto = new BookDto();
        dto.setId(b.getId());
        dto.setTitle(b.getTitle());
        dto.setAuthor(b.getAuthor());
        dto.setIsbn(b.getIsbn());
        dto.setPublishedDate(b.getPublishedDate());
        dto.setPrice(b.getPrice());
        return dto;
    }

    private Book mapToEntity(BookDto dto) {
        if (dto == null) return null;
        Book b = new Book();
        b.setId(dto.getId());
        b.setTitle(dto.getTitle());
        b.setAuthor(dto.getAuthor());
        b.setIsbn(dto.getIsbn());
        b.setPublishedDate(dto.getPublishedDate());
        b.setPrice(dto.getPrice());
        return b;
    }

    @Override
    public BookDto createBook(BookDto dto) {
        if (dto == null) throw new IllegalArgumentException("BookDto is null");
        if (dto.getIsbn() != null && repo.existsByIsbn(dto.getIsbn())) {
            throw new IllegalArgumentException("ISBN already exists: " + dto.getIsbn());
        }
        Book entity = mapToEntity(dto);
        // Ensure id is null for create
        entity.setId(null);
        Book saved = repo.save(entity);
        return mapToDto(saved);
    }

    @Override
    public BookDto getBookById(Long id) {
        Book b = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        return mapToDto(b);
    }

    @Override
    public List<BookDto> getAllBooks() {
        return repo.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public BookDto updateBook(Long id, BookDto dto) {
        Book existing = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));

        // If ISBN is being changed, make sure the new ISBN is not already used by another book
        String newIsbn = dto.getIsbn();
        if (newIsbn != null && !newIsbn.equals(existing.getIsbn()) && repo.existsByIsbn(newIsbn)) {
            throw new IllegalArgumentException("ISBN already exists: " + newIsbn);
        }

        existing.setTitle(dto.getTitle());
        existing.setAuthor(dto.getAuthor());
        existing.setIsbn(dto.getIsbn());
        existing.setPublishedDate(dto.getPublishedDate());
        existing.setPrice(dto.getPrice());

        Book updated = repo.save(existing);
        return mapToDto(updated);
    }

    @Override
    public void deleteBook(Long id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Book not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
