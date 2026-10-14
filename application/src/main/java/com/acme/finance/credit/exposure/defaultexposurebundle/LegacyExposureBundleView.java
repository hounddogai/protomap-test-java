package com.acme.finance.credit.exposure.defaultexposurebundle;

/** How screens and exports show a legacy exposure bundle. */
public record LegacyExposureBundleView(
        String code,
        String name,
        String priority,
        String cost,
        String categoryText,
        String currencyText,
        String notesText,
        String startsAtText,
        String fiscalPeriod,
        String statusLabel) {}
