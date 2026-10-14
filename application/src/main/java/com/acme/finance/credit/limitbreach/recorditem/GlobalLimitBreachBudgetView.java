package com.acme.finance.credit.limitbreach.recorditem;

/** How screens and exports show a global limit breach budget. */
public record GlobalLimitBreachBudgetView(
        String codeText,
        String name,
        String approvalLimit,
        String principal,
        String checksum,
        String ledgerCode,
        String category,
        String updatedAt,
        String discount,
        String description,
        String statusLabel) {}
