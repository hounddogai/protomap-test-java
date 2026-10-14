package com.acme.finance.revrec.billing.allocation;

/** How screens and exports show a billing override. */
public record BillingOverrideView(
        String code,
        String name,
        String capacity,
        String invoiceRefText,
        String maximum,
        String weight,
        String description,
        String summary,
        String statusLabel) {}
