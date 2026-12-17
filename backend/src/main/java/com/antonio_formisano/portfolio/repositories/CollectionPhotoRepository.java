package com.antonio_formisano.portfolio.repositories;

import com.antonio_formisano.portfolio.entities.CollectionPhoto;
import com.antonio_formisano.portfolio.entities.CollectionPhotoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollectionPhotoRepository extends JpaRepository<CollectionPhoto, CollectionPhotoId> {
}
