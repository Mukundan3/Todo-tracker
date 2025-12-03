package com.example.Project.repository;

import com.example.Project.domain.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    // Find a user by their username field
    User findByUsername(String username);
}