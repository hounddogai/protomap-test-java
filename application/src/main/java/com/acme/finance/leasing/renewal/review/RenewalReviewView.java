package com.acme.finance.leasing.renewal.review;

/** How screens and exports show a renewal review. */
public record RenewalReviewView(
        String codeText,
        String title,
        String quantity,
        String name,
        String revision,
        String maximumText,
        String amount,
        String notesText,
        String pinned,
        String attempts,
        String visibleText,
        String statusLabel) {}
