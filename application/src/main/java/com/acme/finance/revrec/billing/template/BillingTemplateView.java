package com.acme.finance.revrec.billing.template;

/** How screens and exports show a billing template. */
public record BillingTemplateView(
        String codeText,
        String nameText,
        String notes,
        String attemptsText,
        String statusLabel) {}
