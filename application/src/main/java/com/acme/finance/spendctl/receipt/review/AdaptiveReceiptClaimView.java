package com.acme.finance.spendctl.receipt.review;

/** How screens and exports show a adaptive receipt claim. */
public record AdaptiveReceiptClaimView(
        String code,
        String label,
        String sequenceText,
        String notesText,
        String thresholdText,
        String revision,
        String createdAt,
        String approved,
        String externalRefText,
        String statusLabel) {}
