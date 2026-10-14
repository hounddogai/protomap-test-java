package com.acme.finance.cashmgmt.cashposition.exception;

/** How screens and exports show a cash position exception. */
public record CashPositionExceptionView(
        String code,
        String name,
        String discount,
        String budgetText,
        String amount,
        String tenorDays,
        String title,
        String channel,
        String statusLabel) {}
