package com.usmacorp.items.services;

import com.usmacorp.items.models.*;

import java.util.*;

public interface ItemService {

    List<ItemDto> findAll();

    Optional<ItemDto> findById(Long id);
}
