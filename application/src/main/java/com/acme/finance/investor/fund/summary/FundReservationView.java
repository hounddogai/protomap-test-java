package com.acme.finance.investor.fund.summary;

/** How screens and exports show a fund reservation. */
public record FundReservationView(
        String codeText,
        String name,
        String currency,
        String unit,
        String margin,
        String thresholdText,
        String expiresAt,
        String phone,
        String ratio,
        String statusLabel) {}
