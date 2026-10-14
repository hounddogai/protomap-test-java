package com.acme.finance.regreport.validation.segment;

/** How screens and exports show a validation baseline. */
public record ValidationBaselineView(
        String codeText,
        String label,
        String checksum,
        String timezoneText,
        String fxRate,
        String statusLabel) {}
