package com.acme.finance.revrec.schedule.summary;

/** How screens and exports show a regional schedule checkpoint. */
public record RegionalScheduleCheckpointView(
        String code,
        String title,
        String bookingDateText,
        String segment,
        String notes,
        String batchSize,
        String updatedAt,
        String budget,
        String statusLabel) {}
