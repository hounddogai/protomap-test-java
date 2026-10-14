package com.acme.finance.credit.rating.exception;

/** How screens and exports show a rating exception. */
public record RatingExceptionView(
        String code,
        String name,
        String graceDays,
        String limit,
        String archived,
        String startsAt,
        String costCenter,
        String principal,
        String threshold,
        String unitText,
        String statusLabel) {}
