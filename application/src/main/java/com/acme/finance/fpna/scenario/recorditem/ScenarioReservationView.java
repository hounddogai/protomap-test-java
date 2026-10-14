package com.acme.finance.fpna.scenario.recorditem;

/** How screens and exports show a scenario reservation. */
public record ScenarioReservationView(
        String code,
        String title,
        String countryText,
        String taxRateText,
        String ceilingText,
        String source,
        String updatedAt,
        String statusLabel) {}
