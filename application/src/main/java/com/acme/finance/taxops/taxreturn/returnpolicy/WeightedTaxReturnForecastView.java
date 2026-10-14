package com.acme.finance.taxops.taxreturn.returnpolicy;

/** How screens and exports show a weighted tax return forecast. */
public record WeightedTaxReturnForecastView(
        String code,
        String label,
        String weightText,
        String taxRate,
        String segmentText,
        String interestRate,
        String reviewer,
        String approvedText,
        String statusLabel) {}
