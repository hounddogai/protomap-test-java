package com.acme.finance.leasing.amortization.draft;

/** How screens and exports show a amortization record. */
public record AmortizationRecordView(
        String code,
        String label,
        String graceDays,
        String budget,
        String timezone,
        String statusLabel) {}
