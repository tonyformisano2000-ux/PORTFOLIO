package com.antonio_formisano.portfolio.repositories;

import com.antonio_formisano.portfolio.entities.Photo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoRepository extends JpaRepository<Photo, Long> {
}
