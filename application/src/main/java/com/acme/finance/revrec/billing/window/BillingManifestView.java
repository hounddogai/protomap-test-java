package com.acme.finance.revrec.billing.window;

/** How screens and exports show a billing manifest. */
public record BillingManifestView(
        String codeText,
        String label,
        String expiresAt,
        String channelText,
        String costCenterText,
        String startsAtText,
        String weight,
        String glAccount,
        String cost,
        String archivedText,
        String statusLabel) {}
