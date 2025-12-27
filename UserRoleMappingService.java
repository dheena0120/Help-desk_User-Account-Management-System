package com.examly.springapp.service;

import com.examly.springapp.model.UserRoleMapping;
import java.util.List;
import java.util.Optional;

public interface UserRoleMappingService {
    UserRoleMapping saveMapping(UserRoleMapping mapping);
    List<UserRoleMapping> getAllMappings();
    UserRoleMapping getMappingById(Long id);
    UserRoleMapping updateMapping(Long id, UserRoleMapping mapping);
    void deleteMapping(Long id);
    List<UserRoleMapping> getMappingsByUserId(Long userId);
    Optional<UserRoleMapping> getMappingByUserIdAndRoleId(Long userId, Long roleId);
}