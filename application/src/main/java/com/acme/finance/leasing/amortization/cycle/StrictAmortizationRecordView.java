package com.acme.finance.leasing.amortization.cycle;

/** How screens and exports show a strict amortization record. */
public record StrictAmortizationRecordView(
        String code,
        String title,
        String notes,
        String retries,
        String quantity,
        String budget,
        String approved,
        String reviewerText,
        String unit,
        String statusLabel) {}
