package com.acme.finance.credit.covenant.target;

/** How screens and exports show a covenant forecast. */
public record CovenantForecastView(
        String code,
        String title,
        String description,
        String startsAt,
        String externalRef,
        String tenorDays,
        String sequence,
        String approved,
        String floorValue,
        String archived,
        String principal,
        String statusLabel) {}
