package com.acme.finance.investor.nav.preference;

/** How screens and exports show a default nav preference. */
public record DefaultNavPreferenceView(
        String code,
        String label,
        String bookingDate,
        String valueDateText,
        String endsAt,
        String statusLabel) {}
