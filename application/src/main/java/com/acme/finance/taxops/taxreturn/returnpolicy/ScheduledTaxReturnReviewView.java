package com.acme.finance.taxops.taxreturn.returnpolicy;

/** How screens and exports show a scheduled tax return review. */
public record ScheduledTaxReturnReviewView(
        String code,
        String title,
        String updatedAt,
        String batchSize,
        String label,
        String statusLabel) {}
