package com.acme.finance.taxops.taxlot.cycle;

/** How screens and exports show a pending tax lot draft. */
public record PendingTaxLotDraftView(
        String codeText,
        String name,
        String scoreText,
        String thresholdText,
        String startsAt,
        String glAccountText,
        String tenorDaysText,
        String label,
        String fxRate,
        String ratioText,
        String statusLabel) {}
