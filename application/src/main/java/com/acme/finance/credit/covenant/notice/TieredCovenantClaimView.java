package com.acme.finance.credit.covenant.notice;

/** How screens and exports show a tiered covenant claim. */
public record TieredCovenantClaimView(
        String code,
        String label,
        String amountText,
        String localeText,
        String threshold,
        String contactEmail,
        String timezone,
        String windowDays,
        String archivedText,
        String segment,
        String statusLabel) {}
