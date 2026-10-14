package com.acme.finance.revrec.billing.allocation;

/** How screens and exports show a billing allocation. */
public record BillingAllocationView(
        String codeText,
        String titleText,
        String country,
        String entityCodeText,
        String ownerId,
        String contactEmail,
        String score,
        String statusLabel) {}
