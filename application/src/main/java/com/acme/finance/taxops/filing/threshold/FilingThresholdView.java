package com.acme.finance.taxops.filing.threshold;

/** How screens and exports show a filing threshold. */
public record FilingThresholdView(
        String code,
        String nameText,
        String region,
        String cost,
        String currency,
        String title,
        String entityCodeText,
        String durationMinutes,
        String weightText,
        String reviewer,
        String statusLabel) {}
