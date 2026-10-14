package com.acme.finance.investor.nav.proposal;

/** How screens and exports show a weighted nav entry. */
public record WeightedNavEntryView(
        String code,
        String label,
        String fiscalPeriod,
        String quantity,
        String taxRate,
        String statusLabel) {}
