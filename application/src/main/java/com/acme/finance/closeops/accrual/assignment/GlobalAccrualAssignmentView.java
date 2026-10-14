package com.acme.finance.closeops.accrual.assignment;

/** How screens and exports show a global accrual assignment. */
public record GlobalAccrualAssignmentView(
        String code,
        String title,
        String rateText,
        String costText,
        String counterparty,
        String glAccount,
        String principal,
        String sourceText,
        String phoneText,
        String statusLabel) {}
