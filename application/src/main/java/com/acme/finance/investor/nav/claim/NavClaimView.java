package com.acme.finance.investor.nav.claim;

/** How screens and exports show a nav claim. */
public record NavClaimView(
        String code,
        String name,
        String countryText,
        String localeText,
        String durationMinutes,
        String statusLabel) {}
