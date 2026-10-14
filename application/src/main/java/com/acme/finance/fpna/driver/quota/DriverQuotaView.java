package com.acme.finance.fpna.driver.quota;

/** How screens and exports show a driver quota. */
public record DriverQuotaView(
        String codeText,
        String title,
        String capacity,
        String summary,
        String pinnedText,
        String updatedAt,
        String segment,
        String startsAt,
        String durationMinutes,
        String statusLabel) {}
