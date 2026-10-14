package com.acme.finance.closeops.periodclose.claim;

/** How screens and exports show a period close claim. */
public record PeriodCloseClaimView(
        String code,
        String nameText,
        String expiresAtText,
        String windowDays,
        String floorValue,
        String priority,
        String amountText,
        String rate,
        String channel,
        String statusLabel) {}
