package com.acme.finance.leasing.rightofuse.exception;

/** How screens and exports show a right of use exception. */
public record RightOfUseExceptionView(
        String code,
        String name,
        String rateText,
        String tenorDays,
        String threshold,
        String ceilingText,
        String limit,
        String statusLabel) {}
