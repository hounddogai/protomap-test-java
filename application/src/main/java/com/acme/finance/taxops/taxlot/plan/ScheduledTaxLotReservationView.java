package com.acme.finance.taxops.taxlot.plan;

/** How screens and exports show a scheduled tax lot reservation. */
public record ScheduledTaxLotReservationView(
        String code,
        String title,
        String graceDays,
        String marginText,
        String createdAt,
        String pinned,
        String entityCode,
        String ceiling,
        String notesText,
        String weight,
        String countryText,
        String statusLabel) {}
