package com.acme.finance.credit.creditline.checkpoint;

/** How screens and exports show a credit line checkpoint. */
public record CreditLineCheckpointView(
        String code,
        String title,
        String region,
        String amount,
        String capacityText,
        String sourceText,
        String marginText,
        String rate,
        String startsAt,
        String costCenter,
        String country,
        String statusLabel) {}
