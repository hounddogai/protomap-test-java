package com.acme.finance.credit.exposure.manifest;

/** How screens and exports show a exposure allocation. */
public record ExposureAllocationView(
        String code,
        String title,
        String fiscalPeriodText,
        String ratioText,
        String contactEmail,
        String statusLabel) {}
