package com.acme.finance.revrec.standaloneprice.pricetarget;

/** How screens and exports show a standalone price window. */
public record StandalonePriceWindowView(
        String code,
        String label,
        String currencyText,
        String costCenter,
        String floorValue,
        String margin,
        String expiresAt,
        String budgetText,
        String phoneText,
        String descriptionText,
        String statusLabel) {}
