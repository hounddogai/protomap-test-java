package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** How screens and exports show a cash position window. */
public record CashPositionWindowView(
        String code,
        String name,
        String priorityText,
        String tenorDays,
        String windowDays,
        String statusLabel) {}
