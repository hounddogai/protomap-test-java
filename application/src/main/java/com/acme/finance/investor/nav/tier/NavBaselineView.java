package com.acme.finance.investor.nav.tier;

/** How screens and exports show a nav baseline. */
public record NavBaselineView(
        String code,
        String labelText,
        String locale,
        String exposure,
        String glAccount,
        String entityCodeText,
        String source,
        String currencyText,
        String graceDays,
        String statusLabel) {}
