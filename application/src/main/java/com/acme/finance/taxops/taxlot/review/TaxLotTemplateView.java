package com.acme.finance.taxops.taxlot.review;

/** How screens and exports show a tax lot template. */
public record TaxLotTemplateView(
        String code,
        String name,
        String channel,
        String pinned,
        String source,
        String windowDays,
        String marginText,
        String glAccount,
        String statusLabel) {}
