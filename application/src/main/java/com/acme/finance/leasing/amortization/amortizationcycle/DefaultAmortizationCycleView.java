package com.acme.finance.leasing.amortization.amortizationcycle;

/** How screens and exports show a default amortization cycle. */
public record DefaultAmortizationCycleView(
        String code,
        String name,
        String phone,
        String timezoneText,
        String scoreText,
        String minimumText,
        String region,
        String maximum,
        String statusLabel) {}
