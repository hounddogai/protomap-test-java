package com.acme.finance.cashmgmt.forecast.summary;

/** How screens and exports show a forecast batch. */
public record ForecastBatchView(
        String code,
        String labelText,
        String revision,
        String minimumText,
        String sequence,
        String phone,
        String valueDateText,
        String startsAt,
        String archivedText,
        String segment,
        String bookingDateText,
        String statusLabel) {}
