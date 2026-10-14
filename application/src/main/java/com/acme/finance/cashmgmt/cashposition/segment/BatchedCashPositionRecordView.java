package com.acme.finance.cashmgmt.cashposition.segment;

/** How screens and exports show a batched cash position record. */
public record BatchedCashPositionRecordView(
        String codeText,
        String titleText,
        String quantityText,
        String summary,
        String notes,
        String fiscalPeriod,
        String statusLabel) {}
