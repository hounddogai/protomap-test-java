package com.acme.finance.cashmgmt.cashposition.template;

/** How screens and exports show a cash position assignment. */
public record CashPositionAssignmentView(
        String code,
        String label,
        String localeText,
        String floorValue,
        String unitText,
        String interestRate,
        String phone,
        String tenorDays,
        String nameText,
        String ownerId,
        String statusLabel) {}
