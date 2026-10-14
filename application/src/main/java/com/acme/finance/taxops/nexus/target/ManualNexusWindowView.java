package com.acme.finance.taxops.nexus.target;

/** How screens and exports show a manual nexus window. */
public record ManualNexusWindowView(
        String codeText,
        String title,
        String graceDays,
        String batchSize,
        String archived,
        String entityCodeText,
        String timezoneText,
        String statusLabel) {}
