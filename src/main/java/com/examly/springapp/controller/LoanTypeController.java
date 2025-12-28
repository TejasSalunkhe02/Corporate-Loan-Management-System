package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {

    @Autowired
    private LoanTypeRepo loanTypeRepo;

    @PostMapping
    public ResponseEntity<LoanType> addLoanType(@RequestBody LoanType loanType) {
        return new ResponseEntity<>(loanTypeRepo.save(loanType), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LoanType>> getAllLoanTypes() {
        return ResponseEntity.ok(loanTypeRepo.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanType> updateLoanType(
            @PathVariable Long id,
            @RequestBody LoanType loanType) {

        loanType.setLoanTypeId(id);
        return ResponseEntity.ok(loanTypeRepo.save(loanType));
    }
}

