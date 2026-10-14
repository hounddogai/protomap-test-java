package com.acme.finance.revrec.standaloneprice.preference;

/** How screens and exports show a standalone price summary. */
public record StandalonePriceSummaryView(
        String codeText,
        String name,
        String windowDays,
        String updatedAt,
        String statusLabel) {}
