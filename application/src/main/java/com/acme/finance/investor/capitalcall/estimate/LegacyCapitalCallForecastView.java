package com.acme.finance.investor.capitalcall.estimate;

/** How screens and exports show a legacy capital call forecast. */
public record LegacyCapitalCallForecastView(
        String code,
        String titleText,
        String reviewer,
        String bookingDateText,
        String currencyText,
        String retriesText,
        String pinned,
        String entityCode,
        String windowDays,
        String timezone,
        String statusLabel) {}
