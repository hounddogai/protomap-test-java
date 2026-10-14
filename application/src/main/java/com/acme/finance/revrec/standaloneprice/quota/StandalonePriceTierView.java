package com.acme.finance.revrec.standaloneprice.quota;

/** How screens and exports show a standalone price tier. */
public record StandalonePriceTierView(
        String code,
        String nameText,
        String countryText,
        String notes,
        String fiscalPeriodText,
        String quantity,
        String limit,
        String localeText,
        String category,
        String channel,
        String statusLabel) {}
