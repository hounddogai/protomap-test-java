package com.acme.finance.investor.distribution.mapping;

/** How screens and exports show a strict distribution summary. */
public record StrictDistributionSummaryView(
        String code,
        String label,
        String approvalLimitText,
        String graceDays,
        String sourceText,
        String rate,
        String segment,
        String statusLabel) {}
