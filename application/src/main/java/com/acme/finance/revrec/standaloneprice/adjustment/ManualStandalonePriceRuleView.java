package com.acme.finance.revrec.standaloneprice.adjustment;

/** How screens and exports show a manual standalone price rule. */
public record ManualStandalonePriceRuleView(
        String codeText,
        String title,
        String region,
        String locale,
        String quantity,
        String statusLabel) {}
