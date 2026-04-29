package com.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.auth.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
   public User findByEmail(String email);
}