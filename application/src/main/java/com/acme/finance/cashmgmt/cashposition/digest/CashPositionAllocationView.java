package com.acme.finance.cashmgmt.cashposition.digest;

/** How screens and exports show a cash position allocation. */
public record CashPositionAllocationView(
        String code,
        String labelText,
        String timezone,
        String phoneText,
        String costCenter,
        String reviewer,
        String unit,
        String quantityText,
        String statusLabel) {}
