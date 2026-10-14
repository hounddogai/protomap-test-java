package com.acme.finance.cashmgmt.sweep.target;

/** How screens and exports show a global sweep assignment. */
public record GlobalSweepAssignmentView(
        String code,
        String title,
        String notes,
        String batchSize,
        String locale,
        String channelText,
        String rate,
        String durationMinutes,
        String statusLabel) {}
