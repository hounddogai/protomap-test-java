package com.acme.finance.leasing.remeasurement.overrideitem;

/** How screens and exports show a remeasurement override. */
public record RemeasurementOverrideView(
        String code,
        String title,
        String tenorDays,
        String endsAt,
        String interestRateText,
        String startsAt,
        String durationMinutesText,
        String cost,
        String statusLabel) {}
