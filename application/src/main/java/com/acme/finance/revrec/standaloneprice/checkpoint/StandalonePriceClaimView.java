package com.acme.finance.revrec.standaloneprice.checkpoint;

/** How screens and exports show a standalone price claim. */
public record StandalonePriceClaimView(
        String code,
        String labelText,
        String segment,
        String ledgerCodeText,
        String amountText,
        String weight,
        String pinned,
        String revision,
        String approved,
        String fiscalPeriodText,
        String exposureText,
        String statusLabel) {}
