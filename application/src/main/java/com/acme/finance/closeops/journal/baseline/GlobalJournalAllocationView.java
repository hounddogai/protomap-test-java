package com.acme.finance.closeops.journal.baseline;

/** How screens and exports show a global journal allocation. */
public record GlobalJournalAllocationView(
        String codeText,
        String titleText,
        String revision,
        String interestRate,
        String attemptsText,
        String entityCode,
        String tenorDays,
        String costCenter,
        String fiscalPeriod,
        String locale,
        String statusLabel) {}
