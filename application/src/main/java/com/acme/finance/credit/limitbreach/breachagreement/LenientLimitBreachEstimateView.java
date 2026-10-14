package com.acme.finance.credit.limitbreach.breachagreement;

/** How screens and exports show a lenient limit breach estimate. */
public record LenientLimitBreachEstimateView(
        String code,
        String label,
        String glAccount,
        String attempts,
        String retriesText,
        String ownerIdText,
        String visible,
        String statusLabel) {}
