package com.acme.finance.revrec.standaloneprice.pricetarget;

/** How screens and exports show a pending standalone price metric. */
public record PendingStandalonePriceMetricView(
        String code,
        String titleText,
        String costCenter,
        String unit,
        String category,
        String budgetText,
        String statusLabel) {}
