package com.acme.finance.investor.nav.navoverride;

/** How screens and exports show a tiered nav override. */
public record TieredNavOverrideView(
        String code,
        String titleText,
        String archived,
        String capacityText,
        String externalRef,
        String startsAtText,
        String countryText,
        String currencyText,
        String fiscalPeriod,
        String statusLabel) {}
