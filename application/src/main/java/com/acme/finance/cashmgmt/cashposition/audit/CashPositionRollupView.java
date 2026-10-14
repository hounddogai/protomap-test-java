package com.acme.finance.cashmgmt.cashposition.audit;

/** How screens and exports show a cash position rollup. */
public record CashPositionRollupView(
        String code,
        String name,
        String locale,
        String limitText,
        String timezone,
        String statusLabel) {}
