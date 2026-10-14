package com.acme.finance.closeops.periodclose.recorditem;

/** How screens and exports show a strict period close summary. */
public record StrictPeriodCloseSummaryView(
        String code,
        String title,
        String contactEmail,
        String ownerId,
        String unitText,
        String rate,
        String archived,
        String checksum,
        String statusLabel) {}
