package com.acme.finance.revrec.performanceobligation.allocation;

/** How screens and exports show a performance obligation allocation. */
public record PerformanceObligationAllocationView(
        String code,
        String name,
        String windowDays,
        String tenorDaysText,
        String cost,
        String ceiling,
        String batchSize,
        String ratio,
        String contactEmail,
        String label,
        String limit,
        String statusLabel) {}
