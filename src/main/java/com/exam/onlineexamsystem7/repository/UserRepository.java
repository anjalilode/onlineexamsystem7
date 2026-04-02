package com.exam.onlineexamsystem7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exam.onlineexamsystem7.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}