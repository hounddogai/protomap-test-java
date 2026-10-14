package com.acme.finance.investor.capitalcall.variance;

/** How screens and exports show a adaptive capital call budget. */
public record AdaptiveCapitalCallBudgetView(
        String code,
        String nameText,
        String retries,
        String tenorDays,
        String entityCode,
        String fiscalPeriodText,
        String ownerId,
        String costText,
        String attempts,
        String margin,
        String fxRate,
        String statusLabel) {}
