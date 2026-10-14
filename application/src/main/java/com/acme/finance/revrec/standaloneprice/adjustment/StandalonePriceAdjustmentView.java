package com.acme.finance.revrec.standaloneprice.adjustment;

/** How screens and exports show a standalone price adjustment. */
public record StandalonePriceAdjustmentView(
        String code,
        String label,
        String fiscalPeriod,
        String batchSize,
        String ownerId,
        String statusLabel) {}
