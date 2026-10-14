package com.acme.finance.revrec.schedule.variance;

/** How screens and exports show a schedule variance. */
public record ScheduleVarianceView(
        String code,
        String nameText,
        String rate,
        String category,
        String ownerId,
        String checksum,
        String updatedAt,
        String title,
        String budget,
        String statusLabel) {}
