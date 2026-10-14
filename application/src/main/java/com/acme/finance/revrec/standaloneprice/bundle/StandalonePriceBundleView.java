package com.acme.finance.revrec.standaloneprice.bundle;

/** How screens and exports show a standalone price bundle. */
public record StandalonePriceBundleView(
        String code,
        String titleText,
        String capacityText,
        String archivedText,
        String checksumText,
        String region,
        String margin,
        String approvalLimit,
        String rate,
        String statusLabel) {}
