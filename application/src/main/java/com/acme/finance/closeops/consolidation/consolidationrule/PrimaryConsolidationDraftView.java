package com.acme.finance.closeops.consolidation.consolidationrule;

/** How screens and exports show a primary consolidation draft. */
public record PrimaryConsolidationDraftView(
        String code,
        String label,
        String reviewer,
        String retries,
        String fiscalPeriod,
        String tenorDaysText,
        String description,
        String contactEmail,
        String statusLabel) {}
