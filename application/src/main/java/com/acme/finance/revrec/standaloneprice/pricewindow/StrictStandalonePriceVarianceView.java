package com.acme.finance.revrec.standaloneprice.pricewindow;

/** How screens and exports show a strict standalone price variance. */
public record StrictStandalonePriceVarianceView(
        String codeText,
        String nameText,
        String ownerId,
        String notes,
        String rateText,
        String statusLabel) {}
