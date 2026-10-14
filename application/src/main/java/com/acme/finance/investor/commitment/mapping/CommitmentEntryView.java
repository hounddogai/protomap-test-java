package com.acme.finance.investor.commitment.mapping;

/** How screens and exports show a commitment entry. */
public record CommitmentEntryView(
        String code,
        String label,
        String invoiceRefText,
        String principal,
        String updatedAt,
        String notes,
        String statusLabel) {}
