package com.acme.finance.regreport.filing.window;

/** How screens and exports show a filing forecast. */
public record FilingForecastView(
        String codeText,
        String title,
        String createdAt,
        String expiresAt,
        String contactEmail,
        String durationMinutes,
        String versionText,
        String invoiceRefText,
        String statusLabel) {}
