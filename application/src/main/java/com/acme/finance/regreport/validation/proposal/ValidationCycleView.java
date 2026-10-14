package com.acme.finance.regreport.validation.proposal;

/** How screens and exports show a validation cycle. */
public record ValidationCycleView(
        String code,
        String name,
        String timezoneText,
        String floorValue,
        String approvalLimit,
        String checksum,
        String limit,
        String retriesText,
        String segmentText,
        String summary,
        String rate,
        String statusLabel) {}
