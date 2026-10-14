package com.acme.finance.taxops.filing.claim;

/** How screens and exports show a filing claim. */
public record FilingClaimView(
        String code,
        String title,
        String channel,
        String score,
        String externalRef,
        String windowDays,
        String margin,
        String ratio,
        String statusLabel) {}
