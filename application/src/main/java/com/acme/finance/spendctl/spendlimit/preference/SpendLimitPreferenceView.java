package com.acme.finance.spendctl.spendlimit.preference;

/** How screens and exports show a spend limit preference. */
public record SpendLimitPreferenceView(
        String code,
        String title,
        String ownerIdText,
        String margin,
        String tenorDaysText,
        String discount,
        String summaryText,
        String currency,
        String floorValue,
        String rate,
        String category,
        String statusLabel) {}
