package com.example.assesment.service;

import com.example.assesment.DTOs.AddBookRequest;
import com.example.assesment.DTOs.BookResponseDTO;
import com.example.assesment.Model.Book;
import com.example.assesment.Model.Inventory;
import com.example.assesment.Model.Location;
import com.example.assesment.repository.BookRepository;
import com.example.assesment.repository.InventoryRepository;
import com.example.assesment.repository.LocationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private LocationRepository locationRepository;

    @InjectMocks
    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddBook_NewBookAndLocation() {
        AddBookRequest request = new AddBookRequest();
        request.setName("Book A");
        request.setLocationName("Location A");
        request.setQuantity(10);

        when(bookRepository.findByName("Book A")).thenReturn(Optional.empty());
        when(locationRepository.findByName("Location A")).thenReturn(Optional.empty());

        String result = inventoryService.addBook(request);

        verify(bookRepository, times(1)).save(any(Book.class));
        verify(locationRepository, times(1)).save(any(Location.class));
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
        assertEquals("Book added successfully", result);
    }

    @Test
    void testAddBook_ExistingBookAndLocation() {
        AddBookRequest request = new AddBookRequest();
        request.setName("Book A");
        request.setLocationName("Location A");
        request.setQuantity(5);

        Book book = new Book();
        book.setId(1L);
        book.setName("Book A");

        Location location = new Location();
        location.setId(1L);
        location.setName("Location A");

        Inventory inventory = new Inventory();
        inventory.setBook(book);
        inventory.setLocation(location);
        inventory.setAvailableQty(10);

        when(bookRepository.findByName("Book A")).thenReturn(Optional.of(book));
        when(locationRepository.findByName("Location A")).thenReturn(Optional.of(location));
        when(inventoryRepository.findByBookIdAndLocationId(1L, 1L)).thenReturn(Optional.of(inventory));

        String result = inventoryService.addBook(request);

        verify(inventoryRepository, times(1)).save(any(Inventory.class));
        assertEquals("Book quantity updated successfully", result);
    }

    @Test
    void testGetBooksWithAvailableQty_BookExists() {
        Book book = new Book();
        book.setId(1L);
        book.setName("Book A");

        Location location = new Location();
        location.setId(1L);
        location.setName("Location A");

        Inventory inventory = new Inventory();
        inventory.setBook(book);
        inventory.setLocation(location);
        inventory.setAvailableQty(10);

        when(bookRepository.findById(1)).thenReturn(Optional.of(book));
        when(inventoryRepository.findByBookIdAndAvailableQtyGreaterThan(1, 0))
                .thenReturn(java.util.List.of(inventory));

        BookResponseDTO response = inventoryService.getBooksWithAvailableQty(1);

        assertEquals("Book A", response.getName());
        assertEquals(1, response.getLocations().size());
        assertEquals(10, response.getLocations().get(0).getAvailableQty());
    }

    @Test
    void testGetBooksWithAvailableQty_BookDoesNotExist() {
        when(bookRepository.findById(1)).thenReturn(Optional.empty());

        BookResponseDTO response = inventoryService.getBooksWithAvailableQty(1);

        assertEquals(null, response.getName());
        assertEquals(0, response.getLocations().size());
    }
}