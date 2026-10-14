package com.acme.finance.investor.fund.preference;

/** How screens and exports show a fallback fund preference. */
public record FallbackFundPreferenceView(
        String code,
        String labelText,
        String ratioText,
        String description,
        String ownerId,
        String capacity,
        String statusLabel) {}
