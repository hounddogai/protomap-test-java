package com.acme.finance.investor.fund.reservation;

/** How screens and exports show a weighted fund reservation. */
public record WeightedFundReservationView(
        String code,
        String titleText,
        String cost,
        String pinnedText,
        String margin,
        String statusLabel) {}
