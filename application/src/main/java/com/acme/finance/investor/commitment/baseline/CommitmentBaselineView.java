package com.acme.finance.investor.commitment.baseline;

/** How screens and exports show a commitment baseline. */
public record CommitmentBaselineView(
        String code,
        String titleText,
        String batchSize,
        String bookingDateText,
        String budgetText,
        String approved,
        String interestRate,
        String glAccount,
        String description,
        String statusLabel) {}
