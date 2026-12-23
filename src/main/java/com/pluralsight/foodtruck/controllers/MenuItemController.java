package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.models.Truck;
import com.pluralsight.foodtruck.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Receives every request for /menu-items and decides the answer.
@RestController
@RequestMapping("/menu-items")
@CrossOrigin
public class MenuItemController {
    // a menu item controller depends on the service layer
    private MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService){
        this.menuItemService = menuItemService;
    }

    // GET /menu-items
    @GetMapping
    public List<MenuItem> getAll() {
        // return every menu item (200 OK)
        return menuItemService.getAll();
    }

    // GET /menu-items/3
    @GetMapping("/{id}")
    public MenuItem getById(@PathVariable int id) {
        // return the menu item with this id (200 OK)
        // an unknown id answers 404 Not Found, with a message that names the id
        MenuItem menuItem = menuItemService.getById(id);
        if (menuItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        return menuItem;
    }

    // POST /menu-items
    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem menuItem) {
        // insert the menu item and return it, with its new id, with status 201 Created
        try {
            MenuItem saved = menuItemService.create(menuItem);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }catch (IllegalArgumentException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    // PUT /menu-items/3
    @PutMapping("/{id}")
    public MenuItem update(@PathVariable int id, @RequestBody MenuItem menuItem) {
        // replace every field of the menu item and return it (200 OK)
        // an unknown id answers 404 Not Found
        MenuItem updated = menuItemService.update(id, menuItem);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        return updated;
    }

    // DELETE /menu-items/3
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete the menu item and answer 204 No Content
        // an unknown id answers 404 Not Found
        if (menuItemService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        menuItemService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
