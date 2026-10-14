package com.acme.finance.cashmgmt.cashposition.positiontemplate;

/** How screens and exports show a cash position segment. */
public record CashPositionSegmentView(
        String code,
        String title,
        String graceDaysText,
        String exposure,
        String source,
        String visibleText,
        String name,
        String entityCodeText,
        String statusLabel) {}
