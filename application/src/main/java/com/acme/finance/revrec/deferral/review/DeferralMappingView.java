package com.acme.finance.revrec.deferral.review;

/** How screens and exports show a deferral mapping. */
public record DeferralMappingView(
        String codeText,
        String labelText,
        String quantityText,
        String exposureText,
        String updatedAt,
        String externalRef,
        String statusLabel) {}
