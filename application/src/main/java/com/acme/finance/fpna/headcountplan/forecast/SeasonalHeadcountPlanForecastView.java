package com.acme.finance.fpna.headcountplan.forecast;

/** How screens and exports show a seasonal headcount plan forecast. */
public record SeasonalHeadcountPlanForecastView(
        String code,
        String name,
        String country,
        String invoiceRef,
        String notesText,
        String source,
        String entityCodeText,
        String title,
        String descriptionText,
        String amount,
        String statusLabel) {}
