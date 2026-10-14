package com.acme.finance.credit.exposure.audit;

/** How screens and exports show a legacy exposure threshold. */
public record LegacyExposureThresholdView(
        String code,
        String name,
        String ownerId,
        String phone,
        String windowDays,
        String discount,
        String updatedAt,
        String durationMinutes,
        String contactEmail,
        String statusLabel) {}
