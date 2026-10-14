package com.acme.finance.closeops.accrual.preference;

/** How screens and exports show a regional accrual mapping. */
public record RegionalAccrualMappingView(
        String code,
        String title,
        String ratioText,
        String maximumText,
        String fiscalPeriodText,
        String notes,
        String category,
        String timezone,
        String taxRateText,
        String active,
        String summary,
        String statusLabel) {}
