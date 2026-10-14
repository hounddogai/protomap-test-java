package com.acme.finance.credit.rating.audit;

/** How screens and exports show a rating audit. */
public record RatingAuditView(
        String code,
        String title,
        String externalRef,
        String expiresAt,
        String graceDays,
        String costCenterText,
        String ceiling,
        String limit,
        String statusLabel) {}
