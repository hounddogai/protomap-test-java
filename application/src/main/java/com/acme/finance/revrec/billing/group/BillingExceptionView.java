package com.acme.finance.revrec.billing.group;

/** How screens and exports show a billing exception. */
public record BillingExceptionView(
        String code,
        String titleText,
        String invoiceRefText,
        String principalText,
        String createdAt,
        String statusLabel) {}
