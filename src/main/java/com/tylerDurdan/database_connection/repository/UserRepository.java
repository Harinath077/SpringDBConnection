package com.tylerDurdan.database_connection.repository;

import com.tylerDurdan.database_connection.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByName(String name);
}

