package com.acme.finance.cashmgmt.cashposition.exception;

/** How screens and exports show a cash position claim. */
public record CashPositionClaimView(
        String codeText,
        String label,
        String exposureText,
        String discount,
        String amount,
        String batchSize,
        String windowDays,
        String limitText,
        String attemptsText,
        String statusLabel) {}
