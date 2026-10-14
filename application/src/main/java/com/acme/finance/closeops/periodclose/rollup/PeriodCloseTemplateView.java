package com.acme.finance.closeops.periodclose.rollup;

/** How screens and exports show a period close template. */
public record PeriodCloseTemplateView(
        String code,
        String nameText,
        String createdAt,
        String visible,
        String discount,
        String statusLabel) {}
