package com.acme.finance.revrec.contract.assignment;

/** How screens and exports show a weighted contract assignment. */
public record WeightedContractAssignmentView(
        String codeText,
        String label,
        String approvalLimitText,
        String sourceText,
        String locale,
        String taxRate,
        String weightText,
        String tenorDays,
        String interestRate,
        String sequenceText,
        String descriptionText,
        String statusLabel) {}
