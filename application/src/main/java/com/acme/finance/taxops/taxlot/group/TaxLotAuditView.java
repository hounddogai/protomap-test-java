package com.acme.finance.taxops.taxlot.group;

/** How screens and exports show a tax lot audit. */
public record TaxLotAuditView(
        String codeText,
        String name,
        String summaryText,
        String createdAt,
        String archived,
        String principal,
        String statusLabel) {}
