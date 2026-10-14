package com.acme.finance.regreport.filing.ledger;

/** How screens and exports show a primary filing score. */
public record PrimaryFilingScoreView(
        String code,
        String name,
        String active,
        String capacity,
        String reviewerText,
        String statusLabel) {}
