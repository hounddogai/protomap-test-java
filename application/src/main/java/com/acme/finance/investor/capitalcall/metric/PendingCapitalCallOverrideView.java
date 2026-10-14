package com.acme.finance.investor.capitalcall.metric;

/** How screens and exports show a pending capital call override. */
public record PendingCapitalCallOverrideView(
        String codeText,
        String label,
        String sourceText,
        String weightText,
        String name,
        String segment,
        String fxRate,
        String taxRate,
        String floorValue,
        String checksumText,
        String statusLabel) {}
