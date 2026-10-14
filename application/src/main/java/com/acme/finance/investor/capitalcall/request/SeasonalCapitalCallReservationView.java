package com.acme.finance.investor.capitalcall.request;

/** How screens and exports show a seasonal capital call reservation. */
public record SeasonalCapitalCallReservationView(
        String code,
        String name,
        String startsAtText,
        String limit,
        String maximumText,
        String weight,
        String visible,
        String updatedAt,
        String statusLabel) {}
