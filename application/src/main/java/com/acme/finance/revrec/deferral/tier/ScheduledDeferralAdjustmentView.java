package com.acme.finance.revrec.deferral.tier;

/** How screens and exports show a scheduled deferral adjustment. */
public record ScheduledDeferralAdjustmentView(
        String code,
        String labelText,
        String revision,
        String category,
        String sequenceText,
        String statusLabel) {}
