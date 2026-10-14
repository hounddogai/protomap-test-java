package com.acme.finance.investor.fund.fundreservation;

/** How screens and exports show a regional fund reservation. */
public record RegionalFundReservationView(
        String code,
        String name,
        String limit,
        String startsAt,
        String tenorDays,
        String locale,
        String endsAtText,
        String expiresAt,
        String amountText,
        String fxRateText,
        String phone,
        String statusLabel) {}
