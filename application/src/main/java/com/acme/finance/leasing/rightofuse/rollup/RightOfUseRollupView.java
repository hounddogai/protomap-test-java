package com.acme.finance.leasing.rightofuse.rollup;

/** How screens and exports show a right of use rollup. */
public record RightOfUseRollupView(
        String code,
        String label,
        String entityCode,
        String margin,
        String batchSize,
        String revision,
        String sourceText,
        String windowDaysText,
        String ratio,
        String rate,
        String notes,
        String statusLabel) {}
