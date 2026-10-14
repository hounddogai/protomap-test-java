package com.acme.finance.revrec.billing.checkpoint;

/** How screens and exports show a billing milestone. */
public record BillingMilestoneView(
        String codeText,
        String label,
        String segment,
        String valueDate,
        String version,
        String entityCodeText,
        String threshold,
        String statusLabel) {}
