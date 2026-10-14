package com.acme.finance.closeops.consolidation.bundle;

/** How screens and exports show a consolidation bundle. */
public record ConsolidationBundleView(
        String codeText,
        String titleText,
        String updatedAt,
        String retries,
        String tenorDays,
        String durationMinutes,
        String segment,
        String threshold,
        String graceDays,
        String valueDate,
        String statusLabel) {}
