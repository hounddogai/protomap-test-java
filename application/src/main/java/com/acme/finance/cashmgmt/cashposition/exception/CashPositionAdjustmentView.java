package com.acme.finance.cashmgmt.cashposition.exception;

/** How screens and exports show a cash position adjustment. */
public record CashPositionAdjustmentView(
        String code,
        String labelText,
        String priority,
        String cost,
        String sequence,
        String maximum,
        String valueDate,
        String segment,
        String budgetText,
        String reviewer,
        String interestRate,
        String statusLabel) {}
