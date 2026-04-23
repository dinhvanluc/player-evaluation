package com.example.playerevaluation.repo;

import com.example.playerevaluation.entity.PlayerIndex;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerIndexRepo extends JpaRepository<PlayerIndex, Integer> {
}