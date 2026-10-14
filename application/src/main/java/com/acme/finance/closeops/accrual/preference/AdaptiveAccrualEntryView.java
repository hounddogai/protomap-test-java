package com.acme.finance.closeops.accrual.preference;

/** How screens and exports show a adaptive accrual entry. */
public record AdaptiveAccrualEntryView(
        String codeText,
        String label,
        String description,
        String ledgerCode,
        String tenorDaysText,
        String interestRateText,
        String glAccount,
        String minimum,
        String priority,
        String summaryText,
        String statusLabel) {}
