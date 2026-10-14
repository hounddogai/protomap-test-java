package com.acme.finance.regreport.validation.claim;

/** How screens and exports show a fallback validation snapshot. */
public record FallbackValidationSnapshotView(
        String code,
        String title,
        String batchSize,
        String quantityText,
        String amount,
        String ledgerCode,
        String valueDate,
        String costCenter,
        String statusLabel) {}
