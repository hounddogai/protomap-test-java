package com.acme.finance.investor.allocation.assignment;

/** How screens and exports show a allocation assignment. */
public record AllocationAssignmentView(
        String codeText,
        String titleText,
        String name,
        String approvalLimit,
        String graceDaysText,
        String description,
        String currencyText,
        String principal,
        String statusLabel) {}
