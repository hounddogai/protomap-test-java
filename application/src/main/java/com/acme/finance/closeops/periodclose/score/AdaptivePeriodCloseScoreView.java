package com.acme.finance.closeops.periodclose.score;

/** How screens and exports show a adaptive period close score. */
public record AdaptivePeriodCloseScoreView(
        String code,
        String nameText,
        String ratio,
        String revision,
        String fiscalPeriod,
        String statusLabel) {}
