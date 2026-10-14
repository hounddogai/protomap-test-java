package com.acme.finance.taxops.taxreturn.preference;

/** How screens and exports show a tax return preference. */
public record TaxReturnPreferenceView(
        String code,
        String titleText,
        String endsAtText,
        String channelText,
        String unit,
        String fxRateText,
        String statusLabel) {}
