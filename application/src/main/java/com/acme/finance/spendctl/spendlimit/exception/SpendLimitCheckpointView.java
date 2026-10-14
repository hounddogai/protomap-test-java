package com.acme.finance.spendctl.spendlimit.exception;

/** How screens and exports show a spend limit checkpoint. */
public record SpendLimitCheckpointView(
        String code,
        String title,
        String entityCode,
        String fxRate,
        String fiscalPeriod,
        String statusLabel) {}
