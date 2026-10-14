package com.acme.finance.credit.creditline.audit;

/** How screens and exports show a credit line rollup. */
public record CreditLineRollupView(
        String code,
        String name,
        String notes,
        String threshold,
        String quantityText,
        String channelText,
        String updatedAt,
        String valueDate,
        String statusLabel) {}
