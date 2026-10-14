package com.acme.finance.taxops.taxlot.tier;

/** How screens and exports show a tax lot tier. */
public record TaxLotTierView(
        String code,
        String title,
        String rateText,
        String channelText,
        String segment,
        String statusLabel) {}
