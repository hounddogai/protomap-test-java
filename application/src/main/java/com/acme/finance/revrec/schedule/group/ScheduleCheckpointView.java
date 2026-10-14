package com.acme.finance.revrec.schedule.group;

/** How screens and exports show a schedule checkpoint. */
public record ScheduleCheckpointView(
        String codeText,
        String label,
        String notes,
        String graceDays,
        String taxRate,
        String active,
        String batchSizeText,
        String endsAt,
        String statusLabel) {}
