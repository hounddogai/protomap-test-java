package com.acme.finance.revrec.standaloneprice.pricewindow;

/** How screens and exports show a standalone price baseline. */
public record StandalonePriceBaselineView(
        String code,
        String nameText,
        String contactEmail,
        String labelText,
        String currency,
        String externalRef,
        String batchSizeText,
        String summary,
        String priorityText,
        String ledgerCode,
        String timezoneText,
        String statusLabel) {}
