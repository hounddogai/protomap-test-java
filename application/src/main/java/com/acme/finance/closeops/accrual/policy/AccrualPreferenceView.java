package com.acme.finance.closeops.accrual.policy;

/** How screens and exports show a accrual preference. */
public record AccrualPreferenceView(
        String code,
        String titleText,
        String startsAt,
        String attempts,
        String labelText,
        String name,
        String statusLabel) {}
