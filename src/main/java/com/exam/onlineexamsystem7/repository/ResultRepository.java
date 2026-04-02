package com.exam.onlineexamsystem7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exam.onlineexamsystem7.model.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
}