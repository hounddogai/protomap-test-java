package com.acme.finance.regreport.statutoryreturn.cycle;

/** How screens and exports show a statutory return policy. */
public record StatutoryReturnPolicyView(
        String code,
        String titleText,
        String retries,
        String ceiling,
        String margin,
        String quantityText,
        String version,
        String priority,
        String checksum,
        String statusLabel) {}
