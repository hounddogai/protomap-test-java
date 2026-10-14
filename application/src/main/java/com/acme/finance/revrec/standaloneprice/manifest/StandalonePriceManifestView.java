package com.acme.finance.revrec.standaloneprice.manifest;

/** How screens and exports show a standalone price manifest. */
public record StandalonePriceManifestView(
        String codeText,
        String title,
        String revision,
        String capacity,
        String cost,
        String bookingDate,
        String amountText,
        String score,
        String currency,
        String statusLabel) {}
