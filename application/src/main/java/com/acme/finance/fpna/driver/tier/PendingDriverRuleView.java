package com.acme.finance.fpna.driver.tier;

/** How screens and exports show a pending driver rule. */
public record PendingDriverRuleView(
        String code,
        String label,
        String checksumText,
        String score,
        String ownerId,
        String endsAt,
        String country,
        String windowDays,
        String timezone,
        String summary,
        String statusLabel) {}
