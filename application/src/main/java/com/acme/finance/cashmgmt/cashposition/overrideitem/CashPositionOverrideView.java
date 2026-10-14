package com.acme.finance.cashmgmt.cashposition.overrideitem;

/** How screens and exports show a cash position override. */
public record CashPositionOverrideView(
        String code,
        String title,
        String expiresAtText,
        String createdAt,
        String sequenceText,
        String costText,
        String summary,
        String statusLabel) {}
