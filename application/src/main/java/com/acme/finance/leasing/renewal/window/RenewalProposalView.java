package com.acme.finance.leasing.renewal.window;

/** How screens and exports show a renewal proposal. */
public record RenewalProposalView(
        String code,
        String label,
        String capacity,
        String margin,
        String currency,
        String glAccount,
        String expiresAt,
        String discountText,
        String graceDays,
        String statusLabel) {}
