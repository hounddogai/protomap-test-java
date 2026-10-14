package com.acme.finance.taxops.withholding.schedule;

/** How screens and exports show a pending withholding baseline. */
public record PendingWithholdingBaselineView(
        String code,
        String titleText,
        String amountText,
        String updatedAt,
        String country,
        String thresholdText,
        String locale,
        String fiscalPeriod,
        String channelText,
        String statusLabel) {}
