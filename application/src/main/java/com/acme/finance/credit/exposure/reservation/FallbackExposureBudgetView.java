package com.acme.finance.credit.exposure.reservation;

/** How screens and exports show a fallback exposure budget. */
public record FallbackExposureBudgetView(
        String code,
        String nameText,
        String label,
        String descriptionText,
        String startsAt,
        String endsAt,
        String visibleText,
        String segment,
        String batchSize,
        String amount,
        String region,
        String statusLabel) {}
