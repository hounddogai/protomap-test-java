package com.acme.finance.credit.covenant.preference;

/** How screens and exports show a manual covenant tier. */
public record ManualCovenantTierView(
        String code,
        String name,
        String margin,
        String valueDate,
        String taxRateText,
        String statusLabel) {}
