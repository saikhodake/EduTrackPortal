package com.marvellous.MarvellousPortal.controller;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import com.marvellous.MarvellousPortal.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/batches")
public class BatchEntryController {

    @Autowired
    private BatchEntryService batchEntryService;

    @GetMapping
    public List<BatchEntry> getAll() {
        return batchEntryService.getAll();
    }

    @PostMapping("/id")
    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry myentry) {
        try {
            batchEntryService.saveEntry(myentry);
            return new ResponseEntity<>(myentry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/id/{myid}")
    public ResponseEntity<?> getBatchEntryById(@PathVariable Integer myid) {
        return batchEntryService.findById(myid)
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/id/{myid}")
    public ResponseEntity<String> deleteEntryById(@PathVariable Integer myid) {
        if (batchEntryService.existsById(myid)) {
            batchEntryService.deleteById(myid);
            return new ResponseEntity<>("Entry deleted successfully", HttpStatus.OK);
        } else
        {
            return new ResponseEntity<>("Entry not found", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/id/{myid}")
    public ResponseEntity<?> updateEntryById(@PathVariable Integer myid, @RequestBody BatchEntry myentry) {
        BatchEntry old = batchEntryService.findById(myid).orElse(null);
        if (old != null) {
            old.setName(myentry.getName());
            old.setFees(myentry.getFees());
            batchEntryService.saveEntry(old);
            return new ResponseEntity<>(old, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Entry not found", HttpStatus.NOT_FOUND);
        }
    }
}
