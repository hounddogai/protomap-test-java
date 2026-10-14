package com.acme.finance.revrec.deferral.tier;

/** How screens and exports show a deferral adjustment. */
public record DeferralAdjustmentView(
        String code,
        String titleText,
        String batchSize,
        String cost,
        String interestRateText,
        String bookingDate,
        String statusLabel) {}
