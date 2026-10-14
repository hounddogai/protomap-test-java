package com.acme.finance.revrec.standaloneprice.rule;

/** How screens and exports show a standalone price slot. */
public record StandalonePriceSlotView(
        String code,
        String name,
        String categoryText,
        String minimum,
        String description,
        String titleText,
        String statusLabel) {}
