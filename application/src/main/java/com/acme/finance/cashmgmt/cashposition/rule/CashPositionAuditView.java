package com.acme.finance.cashmgmt.cashposition.rule;

/** How screens and exports show a cash position audit. */
public record CashPositionAuditView(
        String code,
        String nameText,
        String margin,
        String countryText,
        String scoreText,
        String active,
        String phone,
        String priority,
        String cost,
        String locale,
        String statusLabel) {}
