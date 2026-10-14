package com.acme.finance.credit.rating.draft;

/** How screens and exports show a strict rating draft. */
public record StrictRatingDraftView(
        String codeText,
        String label,
        String valueDate,
        String contactEmail,
        String costText,
        String name,
        String category,
        String amount,
        String bookingDate,
        String visibleText,
        String sourceText,
        String statusLabel) {}
