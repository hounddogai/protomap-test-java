package com.acme.finance.revrec.billing.quota;

/** How screens and exports show a billing quota. */
public record BillingQuotaView(
        String codeText,
        String titleText,
        String version,
        String reviewerText,
        String revision,
        String createdAt,
        String statusLabel) {}
