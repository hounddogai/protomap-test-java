package com.acme.finance.cashmgmt.forecast.agreement;

/** How screens and exports show a strict forecast draft. */
public record StrictForecastDraftView(
        String code,
        String name,
        String bookingDateText,
        String ownerId,
        String notes,
        String minimum,
        String amount,
        String statusLabel) {}
