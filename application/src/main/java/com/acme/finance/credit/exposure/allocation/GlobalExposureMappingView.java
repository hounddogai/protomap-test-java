package com.acme.finance.credit.exposure.allocation;

/** How screens and exports show a global exposure mapping. */
public record GlobalExposureMappingView(
        String codeText,
        String nameText,
        String archived,
        String cost,
        String rateText,
        String ownerIdText,
        String timezoneText,
        String capacity,
        String statusLabel) {}
