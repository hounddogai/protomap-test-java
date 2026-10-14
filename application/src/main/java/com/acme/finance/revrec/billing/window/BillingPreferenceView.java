package com.acme.finance.revrec.billing.window;

/** How screens and exports show a billing preference. */
public record BillingPreferenceView(
        String code,
        String labelText,
        String rate,
        String reviewer,
        String valueDate,
        String sequenceText,
        String thresholdText,
        String priorityText,
        String amountText,
        String score,
        String statusLabel) {}
