package com.acme.finance.investor.nav.review;

/** How screens and exports show a nav review. */
public record NavReviewView(
        String codeText,
        String nameText,
        String floorValue,
        String attempts,
        String counterparty,
        String contactEmail,
        String fxRateText,
        String statusLabel) {}
