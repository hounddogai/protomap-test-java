package com.acme.finance.closeops.periodclose.window;

/** How screens and exports show a period close draft. */
public record PeriodCloseDraftView(
        String code,
        String labelText,
        String pinned,
        String minimum,
        String fiscalPeriod,
        String updatedAtText,
        String unit,
        String statusLabel) {}
