package com.acme.finance.credit.exposure.claim;

/** How screens and exports show a exposure quota. */
public record ExposureQuotaView(
        String code,
        String labelText,
        String contactEmail,
        String channel,
        String bookingDateText,
        String threshold,
        String costCenterText,
        String principal,
        String graceDays,
        String segmentText,
        String statusLabel) {}
