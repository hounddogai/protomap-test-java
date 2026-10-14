package com.acme.finance.cashmgmt.cashposition.target;

/** How screens and exports show a lenient cash position target. */
public record LenientCashPositionTargetView(
        String code,
        String label,
        String invoiceRefText,
        String margin,
        String batchSizeText,
        String retries,
        String capacity,
        String statusLabel) {}
