package com.usmacorp.items.controller;

import com.usmacorp.items.models.*;
import com.usmacorp.items.services.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<ItemDto> findAll() {
        return itemService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        Optional<ItemDto> itemDtoOptional = itemService.findById(id);
        if (itemDtoOptional.isPresent()) {
            return ResponseEntity.ok(itemDtoOptional.get());
        } else {
            return ResponseEntity.status(HttpStatusCode.valueOf(404)).body(Collections.singletonMap("message", "Item not found"));
        }
    }
}
