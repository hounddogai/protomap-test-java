package com.acme.finance.taxops.filing.audit;

/** How screens and exports show a tiered filing entry. */
public record TieredFilingEntryView(
        String code,
        String title,
        String limit,
        String visible,
        String glAccount,
        String batchSize,
        String statusLabel) {}
