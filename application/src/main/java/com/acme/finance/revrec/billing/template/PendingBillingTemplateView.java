package com.acme.finance.revrec.billing.template;

/** How screens and exports show a pending billing template. */
public record PendingBillingTemplateView(
        String code,
        String title,
        String createdAtText,
        String reviewer,
        String region,
        String quantity,
        String statusLabel) {}
