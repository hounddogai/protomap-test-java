package com.acme.finance.taxops.provision.provisionsummary;

/** How screens and exports show a default provision preference. */
public record DefaultProvisionPreferenceView(
        String codeText,
        String name,
        String endsAt,
        String durationMinutesText,
        String createdAt,
        String budget,
        String fxRate,
        String statusLabel) {}
