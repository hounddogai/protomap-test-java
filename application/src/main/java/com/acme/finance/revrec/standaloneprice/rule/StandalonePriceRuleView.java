package com.acme.finance.revrec.standaloneprice.rule;

/** How screens and exports show a standalone price rule. */
public record StandalonePriceRuleView(
        String code,
        String titleText,
        String endsAtText,
        String batchSizeText,
        String weight,
        String ownerId,
        String statusLabel) {}
