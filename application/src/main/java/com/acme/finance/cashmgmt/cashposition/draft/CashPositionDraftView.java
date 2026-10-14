package com.acme.finance.cashmgmt.cashposition.draft;

/** How screens and exports show a cash position draft. */
public record CashPositionDraftView(
        String code,
        String title,
        String tenorDays,
        String weightText,
        String approved,
        String region,
        String visible,
        String taxRate,
        String amountText,
        String statusLabel) {}
