package com.acme.finance.credit.covenant.cycle;

/** How screens and exports show a covenant threshold. */
public record CovenantThresholdView(
        String codeText,
        String label,
        String costCenterText,
        String region,
        String durationMinutesText,
        String segment,
        String counterparty,
        String phone,
        String reviewer,
        String capacity,
        String statusLabel) {}
