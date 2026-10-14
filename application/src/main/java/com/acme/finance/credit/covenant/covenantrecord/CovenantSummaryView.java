package com.acme.finance.credit.covenant.covenantrecord;

/** How screens and exports show a covenant summary. */
public record CovenantSummaryView(
        String code,
        String title,
        String updatedAt,
        String source,
        String channel,
        String fiscalPeriod,
        String ledgerCode,
        String priority,
        String score,
        String statusLabel) {}
