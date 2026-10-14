package com.acme.finance.fpna.headcountplan.assignment;

/** How screens and exports show a adaptive headcount plan checkpoint. */
public record AdaptiveHeadcountPlanCheckpointView(
        String code,
        String title,
        String taxRateText,
        String fxRate,
        String counterparty,
        String currencyText,
        String fiscalPeriod,
        String batchSize,
        String valueDateText,
        String statusLabel) {}
