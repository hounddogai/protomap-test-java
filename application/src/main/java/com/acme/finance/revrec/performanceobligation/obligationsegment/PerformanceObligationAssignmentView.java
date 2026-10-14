package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** How screens and exports show a performance obligation assignment. */
public record PerformanceObligationAssignmentView(
        String code,
        String name,
        String ratioText,
        String valueDate,
        String localeText,
        String regionText,
        String updatedAt,
        String taxRate,
        String threshold,
        String checksum,
        String discount,
        String statusLabel) {}
