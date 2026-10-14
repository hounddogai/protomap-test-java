package com.acme.finance.revrec.billing.notice;

/** How screens and exports show a billing entry. */
public record BillingEntryView(
        String codeText,
        String label,
        String interestRate,
        String updatedAt,
        String source,
        String counterpartyText,
        String statusLabel) {}
