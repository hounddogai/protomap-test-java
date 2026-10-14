package com.acme.finance.taxops.nexus.schedule;

/** How screens and exports show a fallback nexus schedule. */
public record FallbackNexusScheduleView(
        String code,
        String nameText,
        String priority,
        String invoiceRefText,
        String versionText,
        String interestRate,
        String unit,
        String descriptionText,
        String statusLabel) {}
