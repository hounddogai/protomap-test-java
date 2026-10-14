package com.acme.finance.spendctl.spendlimit.estimate;

/** How screens and exports show a spend limit metric. */
public record SpendLimitMetricView(
        String code,
        String title,
        String marginText,
        String ledgerCode,
        String notesText,
        String statusLabel) {}
