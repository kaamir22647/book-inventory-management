package com.example.assesment.controller;

import com.example.assesment.DTOs.AddBookRequest;
import com.example.assesment.DTOs.BookResponseDTO;
import com.example.assesment.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<String> addBook(@RequestBody AddBookRequest request) {
        return ResponseEntity.ok(inventoryService.addBook(request));
    }

    @GetMapping
    public ResponseEntity<BookResponseDTO> getBooks(@RequestParam Integer id) {
        return ResponseEntity.ok(inventoryService.getBooksWithAvailableQty(id));
    }
}
