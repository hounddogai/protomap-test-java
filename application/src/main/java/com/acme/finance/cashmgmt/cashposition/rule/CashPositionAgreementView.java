package com.acme.finance.cashmgmt.cashposition.rule;

/** How screens and exports show a cash position agreement. */
public record CashPositionAgreementView(
        String code,
        String title,
        String retries,
        String fxRate,
        String weight,
        String timezoneText,
        String graceDays,
        String exposureText,
        String durationMinutes,
        String costText,
        String updatedAt,
        String statusLabel) {}
