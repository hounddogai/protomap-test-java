package com.acme.finance.fpna.scenario.schedule;

/** How screens and exports show a legacy scenario schedule. */
public record LegacyScenarioScheduleView(
        String code,
        String title,
        String phoneText,
        String amount,
        String updatedAt,
        String retries,
        String budget,
        String category,
        String discount,
        String contactEmail,
        String statusLabel) {}
