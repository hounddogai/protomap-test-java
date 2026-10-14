package com.acme.finance.taxops.withholding.manifest;

/** How screens and exports show a adaptive withholding threshold. */
public record AdaptiveWithholdingThresholdView(
        String code,
        String title,
        String startsAt,
        String tenorDays,
        String timezone,
        String bookingDateText,
        String statusLabel) {}
