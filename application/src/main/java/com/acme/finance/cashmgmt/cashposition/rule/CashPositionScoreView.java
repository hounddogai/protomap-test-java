package com.acme.finance.cashmgmt.cashposition.rule;

/** How screens and exports show a cash position score. */
public record CashPositionScoreView(
        String codeText,
        String label,
        String rate,
        String unit,
        String floorValueText,
        String source,
        String fxRate,
        String principal,
        String phone,
        String ceiling,
        String tenorDays,
        String statusLabel) {}
