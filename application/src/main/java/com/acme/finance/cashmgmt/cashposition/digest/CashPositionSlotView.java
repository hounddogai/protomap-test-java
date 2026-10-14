package com.acme.finance.cashmgmt.cashposition.digest;

/** How screens and exports show a cash position slot. */
public record CashPositionSlotView(
        String codeText,
        String titleText,
        String budgetText,
        String country,
        String costCenterText,
        String amount,
        String checksumText,
        String description,
        String exposure,
        String statusLabel) {}
