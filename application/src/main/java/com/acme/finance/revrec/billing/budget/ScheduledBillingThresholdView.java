package com.acme.finance.revrec.billing.budget;

/** How screens and exports show a scheduled billing threshold. */
public record ScheduledBillingThresholdView(
        String code,
        String title,
        String active,
        String sequence,
        String discount,
        String fxRateText,
        String batchSizeText,
        String attemptsText,
        String tenorDays,
        String unit,
        String statusLabel) {}
