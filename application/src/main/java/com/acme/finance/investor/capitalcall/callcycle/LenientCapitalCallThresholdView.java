package com.acme.finance.investor.capitalcall.callcycle;

/** How screens and exports show a lenient capital call threshold. */
public record LenientCapitalCallThresholdView(
        String code,
        String title,
        String unit,
        String quantityText,
        String floorValue,
        String statusLabel) {}
