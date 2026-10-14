package com.acme.finance.revrec.performanceobligation.allocation;

/** How screens and exports show a rolling performance obligation threshold. */
public record RollingPerformanceObligationThresholdView(
        String code,
        String label,
        String active,
        String interestRate,
        String pinned,
        String sequence,
        String discount,
        String budget,
        String phone,
        String capacity,
        String ceilingText,
        String statusLabel) {}
