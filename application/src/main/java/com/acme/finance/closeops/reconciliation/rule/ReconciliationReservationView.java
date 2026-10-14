package com.acme.finance.closeops.reconciliation.rule;

/** How screens and exports show a reconciliation reservation. */
public record ReconciliationReservationView(
        String code,
        String name,
        String countryText,
        String channel,
        String labelText,
        String weightText,
        String unit,
        String timezoneText,
        String activeText,
        String exposure,
        String statusLabel) {}
