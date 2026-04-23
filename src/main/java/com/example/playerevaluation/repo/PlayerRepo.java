package com.example.playerevaluation.repo;

import com.example.playerevaluation.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepo extends JpaRepository<Player, Integer> {
}