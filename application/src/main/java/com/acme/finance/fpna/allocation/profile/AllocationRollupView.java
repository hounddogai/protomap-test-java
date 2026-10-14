package com.acme.finance.fpna.allocation.profile;

/** How screens and exports show a allocation rollup. */
public record AllocationRollupView(
        String codeText,
        String name,
        String rate,
        String fiscalPeriod,
        String category,
        String graceDays,
        String taxRate,
        String statusLabel) {}
