package com.acme.finance.spendctl.spendlimit.claim;

/** How screens and exports show a spend limit claim. */
public record SpendLimitClaimView(
        String code,
        String label,
        String title,
        String startsAt,
        String costCenter,
        String tenorDays,
        String threshold,
        String endsAtText,
        String approved,
        String statusLabel) {}
