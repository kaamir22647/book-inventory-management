package com.example.assesment.service;

import com.example.assesment.DTOs.AddBookRequest;
import com.example.assesment.DTOs.BookResponseDTO;
import com.example.assesment.DTOs.LocationAvailabilityDTO;
import com.example.assesment.Model.Book;
import com.example.assesment.Model.Inventory;
import com.example.assesment.Model.Location;
import com.example.assesment.repository.BookRepository;
import com.example.assesment.repository.InventoryRepository;
import com.example.assesment.repository.LocationRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class InventoryService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private InventoryRepository inventoryRepository;
    @Autowired
    private LocationRepository locationRepository;

    @Transactional
    public String addBook(AddBookRequest request) {
        Book book = bookRepository.findByName(request.getName()).orElse(new Book());
        if(book.getId() == null) {
            book.setName(request.getName());
            bookRepository.save(book);
        }
        Location location = locationRepository.findByName(request.getLocationName()).orElse(new Location());
        if(location.getId() == null) {
            location.setName(request.getLocationName());
            locationRepository.save(location);
        }
        Optional<Inventory> existingInventory = inventoryRepository.findByBookIdAndLocationId(book.getId(), location.getId());
        if (existingInventory.isPresent()) {
            Inventory inventory = existingInventory.get();
            inventory.setAvailableQty(inventory.getAvailableQty() + request.getQuantity());
            inventoryRepository.save(inventory);
            return "Book quantity updated successfully";
        }
        else {
            Inventory inventory = new Inventory();
            inventory.setBook(book);
            inventory.setLocation(location);
            inventory.setAvailableQty(request.getQuantity());
            inventoryRepository.save(inventory);
        }
        return "Book added successfully";
    }

    public BookResponseDTO getBooksWithAvailableQty(Integer id) {
        BookResponseDTO responseDTO = new BookResponseDTO();
        Optional<Book> bookOpt = bookRepository.findById(id);

        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            responseDTO.setName(book.getName());
            responseDTO.setId(book.getId());
            inventoryRepository.findByBookIdAndAvailableQtyGreaterThan(book.getId().intValue(), 0)
                    .forEach(inventory -> {
                        LocationAvailabilityDTO locationAvailabilityDTO = new LocationAvailabilityDTO();
                        locationAvailabilityDTO.setId(inventory.getLocation().getId());
                        locationAvailabilityDTO.setName(inventory.getLocation().getName());
                        locationAvailabilityDTO.setAvailableQty(inventory.getAvailableQty());
                        responseDTO.getLocations().add(locationAvailabilityDTO);
                    });
        }
        return responseDTO;
    }
}
