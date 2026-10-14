package com.acme.finance.leasing.renewal.renewaldraft;

/** How screens and exports show a capped renewal draft. */
public record CappedRenewalDraftView(
        String codeText,
        String name,
        String locale,
        String minimumText,
        String marginText,
        String updatedAt,
        String statusLabel) {}
