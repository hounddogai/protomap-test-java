package com.acme.finance.closeops.accrual.accrualassignment;

/** How screens and exports show a manual accrual digest. */
public record ManualAccrualDigestView(
        String code,
        String nameText,
        String retries,
        String reviewerText,
        String limit,
        String descriptionText,
        String notes,
        String statusLabel) {}
