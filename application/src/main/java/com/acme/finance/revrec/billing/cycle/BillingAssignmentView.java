package com.acme.finance.revrec.billing.cycle;

/** How screens and exports show a billing assignment. */
public record BillingAssignmentView(
        String codeText,
        String title,
        String nameText,
        String phoneText,
        String capacity,
        String ownerId,
        String statusLabel) {}
