package com.acme.finance.taxops.taxlot.entry;

/** How screens and exports show a pending tax lot segment. */
public record PendingTaxLotSegmentView(
        String code,
        String title,
        String checksum,
        String nameText,
        String taxRateText,
        String exposure,
        String principalText,
        String margin,
        String localeText,
        String statusLabel) {}
