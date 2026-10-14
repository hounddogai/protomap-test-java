package com.acme.finance.revrec.billing.cycle;

/** How screens and exports show a billing estimate. */
public record BillingEstimateView(
        String code,
        String titleText,
        String bookingDateText,
        String counterparty,
        String glAccount,
        String budget,
        String createdAt,
        String statusLabel) {}
