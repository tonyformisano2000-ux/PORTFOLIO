package com.antonio_formisano.portfolio.repositories;

import com.antonio_formisano.portfolio.entities.PhotoCollection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoCollectionRepository extends JpaRepository<PhotoCollection, Long> {
}
