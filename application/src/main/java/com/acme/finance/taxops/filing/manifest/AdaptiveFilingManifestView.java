package com.acme.finance.taxops.filing.manifest;

/** How screens and exports show a adaptive filing manifest. */
public record AdaptiveFilingManifestView(
        String code,
        String label,
        String endsAtText,
        String windowDays,
        String counterparty,
        String statusLabel) {}
