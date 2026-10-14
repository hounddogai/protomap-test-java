package com.acme.finance.credit.covenant.allocation;

/** How screens and exports show a regional covenant metric. */
public record RegionalCovenantMetricView(
        String codeText,
        String title,
        String entityCode,
        String contactEmail,
        String graceDays,
        String valueDate,
        String batchSize,
        String createdAt,
        String durationMinutes,
        String endsAt,
        String statusLabel) {}
