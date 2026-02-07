package com.task.ItemApiApplication.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.task.ItemApiApplication.model.Item;

@Service
public class ItemService {

	   private final List<Item> itemList = new ArrayList<>();

	    public Item addItem(Item item) {
	        itemList.add(item);
	        return item;
	    }

	    public Item getItemById(Long id) {
	        return itemList.stream()
	                .filter(item -> item.getId().equals(id))
	                .findFirst()
	                .orElse(null);
	    }
	    
}
