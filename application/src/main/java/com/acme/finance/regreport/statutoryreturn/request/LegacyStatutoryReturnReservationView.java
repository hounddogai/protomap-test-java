package com.acme.finance.regreport.statutoryreturn.request;

/** How screens and exports show a legacy statutory return reservation. */
public record LegacyStatutoryReturnReservationView(
        String code,
        String nameText,
        String country,
        String maximumText,
        String fxRateText,
        String budget,
        String channel,
        String cost,
        String valueDate,
        String statusLabel) {}
