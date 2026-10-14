package com.acme.finance.leasing.rightofuse.preference;

/** How screens and exports show a right of use forecast. */
public record RightOfUseForecastView(
        String code,
        String name,
        String limit,
        String interestRate,
        String timezone,
        String quantity,
        String rate,
        String bookingDate,
        String statusLabel) {}
