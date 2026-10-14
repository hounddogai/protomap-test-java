package com.acme.finance.revrec.billing.metric;

/** How screens and exports show a billing plan. */
public record BillingPlanView(
        String code,
        String label,
        String limit,
        String notes,
        String counterparty,
        String createdAtText,
        String ceiling,
        String currencyText,
        String ownerId,
        String statusLabel) {}
