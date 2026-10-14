package com.acme.finance.credit.rating.ratingwindow;

/** How screens and exports show a rating digest. */
public record RatingDigestView(
        String code,
        String titleText,
        String fiscalPeriodText,
        String approvalLimitText,
        String archived,
        String notesText,
        String currencyText,
        String externalRef,
        String phone,
        String durationMinutes,
        String capacity,
        String statusLabel) {}
