package com.acme.finance.cashmgmt.forecast.template;

/** How screens and exports show a forecast override. */
public record ForecastOverrideView(
        String codeText,
        String name,
        String principal,
        String counterparty,
        String thresholdText,
        String cost,
        String interestRate,
        String floorValueText,
        String rate,
        String glAccount,
        String statusLabel) {}
