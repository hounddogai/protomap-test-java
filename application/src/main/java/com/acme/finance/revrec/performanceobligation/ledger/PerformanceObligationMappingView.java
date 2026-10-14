package com.acme.finance.revrec.performanceobligation.ledger;

/** How screens and exports show a performance obligation mapping. */
public record PerformanceObligationMappingView(
        String code,
        String titleText,
        String sequence,
        String approved,
        String unitText,
        String entityCode,
        String priorityText,
        String bookingDateText,
        String region,
        String statusLabel) {}
