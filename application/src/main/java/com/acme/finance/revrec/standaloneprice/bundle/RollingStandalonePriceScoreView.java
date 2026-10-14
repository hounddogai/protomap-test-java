package com.acme.finance.revrec.standaloneprice.bundle;

/** How screens and exports show a rolling standalone price score. */
public record RollingStandalonePriceScoreView(
        String code,
        String nameText,
        String batchSizeText,
        String pinned,
        String rate,
        String floorValue,
        String sequence,
        String ledgerCode,
        String statusLabel) {}
