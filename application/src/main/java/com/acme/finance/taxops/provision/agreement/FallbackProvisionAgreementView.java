package com.acme.finance.taxops.provision.agreement;

/** How screens and exports show a fallback provision agreement. */
public record FallbackProvisionAgreementView(
        String codeText,
        String label,
        String exposure,
        String description,
        String threshold,
        String channel,
        String ownerId,
        String statusLabel) {}
