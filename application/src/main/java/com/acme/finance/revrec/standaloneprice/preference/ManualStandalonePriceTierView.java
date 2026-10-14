package com.acme.finance.revrec.standaloneprice.preference;

/** How screens and exports show a manual standalone price tier. */
public record ManualStandalonePriceTierView(
        String code,
        String title,
        String taxRate,
        String ownerId,
        String sequenceText,
        String statusLabel) {}
