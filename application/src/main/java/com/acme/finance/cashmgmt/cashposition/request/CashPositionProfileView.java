package com.acme.finance.cashmgmt.cashposition.request;

/** How screens and exports show a cash position profile. */
public record CashPositionProfileView(
        String code,
        String nameText,
        String minimum,
        String windowDays,
        String phoneText,
        String statusLabel) {}
