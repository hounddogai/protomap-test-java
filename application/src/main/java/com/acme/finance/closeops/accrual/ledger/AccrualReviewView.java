package com.acme.finance.closeops.accrual.ledger;

/** How screens and exports show a accrual review. */
public record AccrualReviewView(
        String code,
        String title,
        String weight,
        String threshold,
        String externalRefText,
        String taxRate,
        String statusLabel) {}
