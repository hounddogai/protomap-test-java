package com.acme.finance.revrec.schedule.rollup;

/** How screens and exports show a schedule rollup. */
public record ScheduleRollupView(
        String codeText,
        String name,
        String countryText,
        String segmentText,
        String startsAt,
        String ownerId,
        String fiscalPeriod,
        String bookingDate,
        String expiresAtText,
        String durationMinutes,
        String costCenter,
        String statusLabel) {}
