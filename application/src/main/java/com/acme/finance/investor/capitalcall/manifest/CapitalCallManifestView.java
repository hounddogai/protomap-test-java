package com.acme.finance.investor.capitalcall.manifest;

/** How screens and exports show a capital call manifest. */
public record CapitalCallManifestView(
        String codeText,
        String name,
        String description,
        String marginText,
        String ceiling,
        String statusLabel) {}
