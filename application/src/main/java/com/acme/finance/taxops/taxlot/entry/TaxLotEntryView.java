package com.acme.finance.taxops.taxlot.entry;

/** How screens and exports show a tax lot entry. */
public record TaxLotEntryView(
        String code,
        String name,
        String version,
        String label,
        String externalRefText,
        String statusLabel) {}
