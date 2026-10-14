package com.acme.finance.spendctl.policybreach.breachforecast;

/** How screens and exports show a default policy breach forecast. */
public record DefaultPolicyBreachForecastView(
        String code,
        String name,
        String invoiceRef,
        String threshold,
        String batchSize,
        String statusLabel) {}
