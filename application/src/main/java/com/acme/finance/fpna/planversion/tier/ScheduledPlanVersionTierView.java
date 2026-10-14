package com.acme.finance.fpna.planversion.tier;

/** How screens and exports show a scheduled plan version tier. */
public record ScheduledPlanVersionTierView(
        String code,
        String name,
        String limitText,
        String ledgerCodeText,
        String retriesText,
        String tenorDays,
        String statusLabel) {}
