package com.acme.finance.investor.capitalcall.template;

/** How screens and exports show a global capital call mapping. */
public record GlobalCapitalCallMappingView(
        String codeText,
        String title,
        String createdAt,
        String expiresAt,
        String checksum,
        String categoryText,
        String updatedAtText,
        String fxRate,
        String version,
        String statusLabel) {}
