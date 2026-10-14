package com.acme.finance.investor.nav.preference;

/** How screens and exports show a regional nav policy. */
public record RegionalNavPolicyView(
        String codeText,
        String name,
        String contactEmail,
        String retries,
        String timezone,
        String maximum,
        String invoiceRefText,
        String attemptsText,
        String taxRate,
        String label,
        String statusLabel) {}
