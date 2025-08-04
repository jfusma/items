package com.usmacorp.items.services;

import com.usmacorp.items.clients.*;
import com.usmacorp.items.models.*;
import feign.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

import java.util.*;
import java.util.stream.*;

@Service
public class ItemServiceFeign implements ItemService {

    @Autowired
    private ProductFeignClient productFeignClient;

    @Override
    public List<ItemDto> findAll() {
        return productFeignClient.findAll()
                .stream()
                .map(product -> {
                    Random random = new Random();
                    int quantity = random.nextInt(10) + 1; // Random quantity between 1 and 10
                    return new ItemDto(product, quantity);
                })
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ItemDto> findById(Long id) {
        Random random = new Random();
        int quantity = random.nextInt(10) + 1;
        try {
            ProductDto product = productFeignClient.findById(id);
            ItemDto item = new ItemDto(product, quantity);
            return Optional.ofNullable(item);
        } catch (FeignException e) {
            return Optional.empty(); // Return empty if product is not found
        }
    }
}
