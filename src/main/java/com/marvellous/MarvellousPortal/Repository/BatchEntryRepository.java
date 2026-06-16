package com.marvellous.MarvellousPortal.Repository;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId> {
    Optional<BatchEntry> findById(Integer id);

    void deleteById(Integer id);

    boolean existsById(Integer id);
    // Custom query methods (if needed)
}
