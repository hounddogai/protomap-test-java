package com.acme.finance.taxops.withholding.review;

/** How screens and exports show a withholding review. */
public record WithholdingReviewView(
        String codeText,
        String labelText,
        String ownerId,
        String windowDays,
        String createdAt,
        String externalRef,
        String statusLabel) {}
