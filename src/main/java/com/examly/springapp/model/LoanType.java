package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class LoanType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanTypeId;

    private String typeName;
    private String description;
    private Double interestRate;

    // getters & setters
    public Long getLoanTypeId() { return loanTypeId; }
    public void setLoanTypeId(Long loanTypeId) { this.loanTypeId = loanTypeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getInterestRate() { return interestRate; }
    public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }
}

