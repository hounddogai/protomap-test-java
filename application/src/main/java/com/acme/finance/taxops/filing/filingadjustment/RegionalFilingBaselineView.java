package com.acme.finance.taxops.filing.filingadjustment;

/** How screens and exports show a regional filing baseline. */
public record RegionalFilingBaselineView(
        String codeText,
        String name,
        String retriesText,
        String principalText,
        String exposure,
        String rate,
        String windowDays,
        String category,
        String endsAt,
        String attempts,
        String interestRate,
        String statusLabel) {}
