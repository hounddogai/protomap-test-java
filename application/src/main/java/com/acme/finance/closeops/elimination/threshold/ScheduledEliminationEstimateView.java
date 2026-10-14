package com.acme.finance.closeops.elimination.threshold;

/** How screens and exports show a scheduled elimination estimate. */
public record ScheduledEliminationEstimateView(
        String code,
        String name,
        String updatedAt,
        String version,
        String channelText,
        String maximum,
        String glAccount,
        String discountText,
        String budgetText,
        String weight,
        String locale,
        String statusLabel) {}
