package com.acme.finance.closeops.periodclose.variance;

/** How screens and exports show a period close batch. */
public record PeriodCloseBatchView(
        String codeText,
        String name,
        String fiscalPeriodText,
        String windowDays,
        String createdAt,
        String capacity,
        String principal,
        String floorValue,
        String costText,
        String pinned,
        String weightText,
        String statusLabel) {}
