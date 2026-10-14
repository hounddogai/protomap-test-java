package com.acme.finance.credit.covenant.covenantrecord;

/** How screens and exports show a manual covenant record. */
public record ManualCovenantRecordView(
        String code,
        String titleText,
        String capacityText,
        String batchSize,
        String interestRate,
        String durationMinutesText,
        String statusLabel) {}
