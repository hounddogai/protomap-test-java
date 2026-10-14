package com.acme.finance.fpna.variance.notice;

/** How screens and exports show a default variance entry. */
public record DefaultVarianceEntryView(
        String code,
        String title,
        String floorValue,
        String retries,
        String phone,
        String tenorDays,
        String locale,
        String glAccountText,
        String rate,
        String budget,
        String contactEmailText,
        String statusLabel) {}
