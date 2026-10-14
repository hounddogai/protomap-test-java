package com.acme.finance.revrec.standaloneprice.draft;

/** How screens and exports show a standalone price draft. */
public record StandalonePriceDraftView(
        String codeText,
        String titleText,
        String ledgerCode,
        String batchSize,
        String country,
        String statusLabel) {}
