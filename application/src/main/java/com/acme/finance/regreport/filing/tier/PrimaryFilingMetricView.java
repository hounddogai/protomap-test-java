package com.acme.finance.regreport.filing.tier;

/** How screens and exports show a primary filing metric. */
public record PrimaryFilingMetricView(
        String code,
        String title,
        String ceilingText,
        String graceDaysText,
        String score,
        String valueDate,
        String pinnedText,
        String approvalLimitText,
        String statusLabel) {}
