package com.acme.finance.cashmgmt.cashposition.reservation;

/** How screens and exports show a adaptive cash position request. */
public record AdaptiveCashPositionRequestView(
        String codeText,
        String label,
        String weight,
        String description,
        String fxRate,
        String statusLabel) {}
