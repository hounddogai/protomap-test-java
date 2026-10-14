package com.acme.finance.credit.covenant.tier;

/** How screens and exports show a capped covenant cycle. */
public record CappedCovenantCycleView(
        String code,
        String title,
        String createdAt,
        String durationMinutes,
        String summaryText,
        String locale,
        String retries,
        String weight,
        String capacity,
        String principalText,
        String statusLabel) {}
