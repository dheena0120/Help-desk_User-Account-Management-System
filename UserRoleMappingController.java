package com.examly.springapp.controller;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    public ResponseEntity<UserRoleMapping> createMapping(@RequestBody UserRoleMapping mapping) {
        UserRoleMapping savedMapping = userRoleMappingService.saveMapping(mapping);
        return new ResponseEntity<>(savedMapping, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> getAllMappings() {
        List<UserRoleMapping> mappings = userRoleMappingService.getAllMappings();
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> getMappingById(@PathVariable Long id) {
        UserRoleMapping mapping = userRoleMappingService.getMappingById(id);
        return ResponseEntity.ok(mapping);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> updateMapping(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        UserRoleMapping updatedMapping = userRoleMappingService.updateMapping(id, mapping);
        return ResponseEntity.ok(updatedMapping);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMapping(@PathVariable Long id) {
        userRoleMappingService.deleteMapping(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getMappingsByUserId(@PathVariable Long userId) {
        List<UserRoleMapping> mappings = userRoleMappingService.getMappingsByUserId(userId);
        if (mappings.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mappings);
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getMappingByUserIdAndRoleId(@PathVariable Long userId, @PathVariable Long roleId) {
        Optional<UserRoleMapping> mapping = userRoleMappingService.getMappingByUserIdAndRoleId(userId, roleId);
        return mapping.map(ResponseEntity::ok).orElse(ResponseEntity.noContent().build());
    }
}