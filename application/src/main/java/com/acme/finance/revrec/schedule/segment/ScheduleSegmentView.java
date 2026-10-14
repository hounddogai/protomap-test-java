package com.acme.finance.revrec.schedule.segment;

/** How screens and exports show a schedule segment. */
public record ScheduleSegmentView(
        String codeText,
        String name,
        String minimum,
        String updatedAt,
        String ledgerCodeText,
        String phoneText,
        String capacity,
        String revision,
        String statusLabel) {}
