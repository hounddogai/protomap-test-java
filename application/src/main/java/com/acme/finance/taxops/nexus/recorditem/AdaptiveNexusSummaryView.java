package com.acme.finance.taxops.nexus.recorditem;

/** How screens and exports show a adaptive nexus summary. */
public record AdaptiveNexusSummaryView(
        String codeText,
        String titleText,
        String weight,
        String fiscalPeriod,
        String revision,
        String currencyText,
        String version,
        String valueDate,
        String interestRate,
        String category,
        String statusLabel) {}
