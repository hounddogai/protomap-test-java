package com.acme.finance.taxops.filing.estimate;

/** How screens and exports show a filing estimate. */
public record FilingEstimateView(
        String code,
        String name,
        String reviewer,
        String unit,
        String interestRate,
        String statusLabel) {}
