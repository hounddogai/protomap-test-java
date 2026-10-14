package com.acme.finance.leasing.lease.budget;

/** How screens and exports show a primary lease budget. */
public record PrimaryLeaseBudgetView(
        String codeText,
        String title,
        String exposure,
        String windowDays,
        String label,
        String visible,
        String priority,
        String counterpartyText,
        String checksum,
        String statusLabel) {}
