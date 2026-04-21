package com.tp.maven.service;

import com.tp.maven.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LibraryServiceTest {

    private LibraryService service;

    @BeforeEach
    void setUp() {
        service = new LibraryService();

        service.addBook(new Book("Clean Code", "Robert Martin", 2008));
        service.addBook(new Book("Effective Java", "Joshua Bloch", 2018));
        service.addBook(new Book("Clean Architecture", "Robert Martin", 2017));
    }

    @Test
    void testCountBooks() {
        assertEquals(3, service.countBooks());
    }

    @Test
    void testFindByAuthor() {
        assertEquals(2, service.findByAuthor("Robert Martin").size());
    }

    @Test
    void testFindByYear() {
        assertEquals(1, service.findByYear(2018).size());
    }
}