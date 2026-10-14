package com.acme.finance.revrec.standaloneprice.request;

/** How screens and exports show a global standalone price variance. */
public record GlobalStandalonePriceVarianceView(
        String codeText,
        String label,
        String retries,
        String segment,
        String threshold,
        String ceiling,
        String floorValueText,
        String fxRate,
        String statusLabel) {}
