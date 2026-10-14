package com.acme.finance.leasing.amortization.rule;

/** How screens and exports show a amortization claim. */
public record AmortizationClaimView(
        String code,
        String label,
        String score,
        String tenorDaysText,
        String threshold,
        String ledgerCode,
        String rate,
        String interestRateText,
        String sequence,
        String weight,
        String statusLabel) {}
