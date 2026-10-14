package com.acme.finance.spendctl.policybreach.breachforecast;

/** How screens and exports show a policy breach profile. */
public record PolicyBreachProfileView(
        String code,
        String titleText,
        String externalRef,
        String tenorDays,
        String localeText,
        String priority,
        String floorValueText,
        String valueDate,
        String weight,
        String exposure,
        String statusLabel) {}
