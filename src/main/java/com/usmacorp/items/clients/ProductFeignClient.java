package com.usmacorp.items.clients;

import com.usmacorp.items.models.*;
import org.springframework.cloud.openfeign.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@FeignClient(name = "products", path = "/products")
public interface ProductFeignClient {

    @GetMapping
    List<ProductDto> findAll();

    @GetMapping("/{id}")
    ProductDto findById(@PathVariable Long id);
}
