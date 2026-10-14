package com.acme.finance.fpna.headcountplan.forecast;

/** How screens and exports show a default headcount plan preference. */
public record DefaultHeadcountPlanPreferenceView(
        String codeText,
        String name,
        String retries,
        String notes,
        String counterparty,
        String rate,
        String glAccount,
        String valueDate,
        String revisionText,
        String bookingDate,
        String weight,
        String statusLabel) {}
