package com.acme.finance.credit.exposure.entry;

/** How screens and exports show a adaptive exposure entry. */
public record AdaptiveExposureEntryView(
        String code,
        String titleText,
        String sequence,
        String timezone,
        String createdAt,
        String unit,
        String statusLabel) {}
