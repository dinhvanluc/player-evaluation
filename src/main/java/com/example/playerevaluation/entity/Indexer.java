package com.example.playerevaluation.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "indexer")
@Getter
@Setter
public class Indexer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "index_id")
    private Integer id;

    private String name;
    private Float valueMin;
    private Float valueMax;
}