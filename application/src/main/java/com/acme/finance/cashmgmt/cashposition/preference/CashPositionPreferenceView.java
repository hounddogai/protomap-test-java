package com.acme.finance.cashmgmt.cashposition.preference;

/** How screens and exports show a cash position preference. */
public record CashPositionPreferenceView(
        String code,
        String label,
        String unit,
        String tenorDays,
        String costCenter,
        String category,
        String approvalLimitText,
        String fiscalPeriod,
        String threshold,
        String glAccount,
        String statusLabel) {}
