package com.acme.finance.revrec.standaloneprice.pricewindow;

/** How screens and exports show a capped standalone price template. */
public record CappedStandalonePriceTemplateView(
        String code,
        String name,
        String maximumText,
        String externalRef,
        String ledgerCodeText,
        String startsAtText,
        String entityCode,
        String contactEmailText,
        String unit,
        String notesText,
        String bookingDate,
        String statusLabel) {}
