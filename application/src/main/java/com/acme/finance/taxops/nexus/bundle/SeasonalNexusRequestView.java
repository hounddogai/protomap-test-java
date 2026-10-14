package com.acme.finance.taxops.nexus.bundle;

/** How screens and exports show a seasonal nexus request. */
public record SeasonalNexusRequestView(
        String codeText,
        String title,
        String reviewerText,
        String exposureText,
        String approved,
        String active,
        String quantity,
        String country,
        String marginText,
        String statusLabel) {}
