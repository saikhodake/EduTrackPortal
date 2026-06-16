package com.marvellous.MarvellousPortal.service;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import com.marvellous.MarvellousPortal.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BatchEntryService {

    @Autowired
    private BatchEntryRepository batchEntryRepository;

    // Create
    public void saveEntry(BatchEntry batchEntry) {
        batchEntryRepository.save(batchEntry);
    }

    // Read All
    public List<BatchEntry> getAll() {
        return batchEntryRepository.findAll();
    }

    // Read by ID
    public Optional<BatchEntry> findById(Integer id) {
        return batchEntryRepository.findById(id);
    }

    // Delete by ID
    public void deleteById(Integer id) {
        batchEntryRepository.deleteById(id);
    }

    // Check existence by ID
    public boolean existsById(Integer id) {
        return batchEntryRepository.existsById(id);
    }
}
