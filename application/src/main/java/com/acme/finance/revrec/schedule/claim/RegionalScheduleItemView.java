package com.acme.finance.revrec.schedule.claim;

/** How screens and exports show a regional schedule item. */
public record RegionalScheduleItemView(
        String code,
        String label,
        String glAccount,
        String region,
        String cost,
        String interestRateText,
        String name,
        String expiresAt,
        String threshold,
        String durationMinutesText,
        String statusLabel) {}
