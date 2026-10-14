package com.acme.finance.investor.capitalcall.estimate;

/** How screens and exports show a capital call variance. */
public record CapitalCallVarianceView(
        String codeText,
        String labelText,
        String costText,
        String title,
        String archivedText,
        String region,
        String score,
        String startsAt,
        String checksumText,
        String counterpartyText,
        String statusLabel) {}
