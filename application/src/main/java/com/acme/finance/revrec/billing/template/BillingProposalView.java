package com.acme.finance.revrec.billing.template;

/** How screens and exports show a billing proposal. */
public record BillingProposalView(
        String code,
        String title,
        String reviewer,
        String discount,
        String segment,
        String amount,
        String statusLabel) {}
