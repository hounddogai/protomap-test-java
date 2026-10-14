package com.acme.finance.cashmgmt.cashposition.metric;

/** How screens and exports show a cash position metric. */
public record CashPositionMetricView(
        String code,
        String name,
        String titleText,
        String country,
        String discount,
        String bookingDate,
        String statusLabel) {}
