package com.acme.finance.cashmgmt.cashposition.positionquota;

/** How screens and exports show a rolling cash position forecast. */
public record RollingCashPositionForecastView(
        String code,
        String title,
        String createdAtText,
        String weight,
        String fxRate,
        String segment,
        String ledgerCode,
        String statusLabel) {}
