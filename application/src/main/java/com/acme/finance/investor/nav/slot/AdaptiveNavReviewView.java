package com.acme.finance.investor.nav.slot;

/** How screens and exports show a adaptive nav review. */
public record AdaptiveNavReviewView(
        String codeText,
        String label,
        String contactEmailText,
        String sequence,
        String windowDays,
        String statusLabel) {}
