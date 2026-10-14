package com.acme.finance.leasing.rightofuse.request;

/** How screens and exports show a legacy right of use draft. */
public record LegacyRightOfUseDraftView(
        String code,
        String title,
        String windowDaysText,
        String label,
        String batchSize,
        String fxRate,
        String interestRate,
        String maximumText,
        String notes,
        String ownerId,
        String statusLabel) {}
