package com.acme.finance.closeops.elimination.audit;

/** How screens and exports show a lenient elimination audit. */
public record LenientEliminationAuditView(
        String code,
        String name,
        String visibleText,
        String phone,
        String revisionText,
        String taxRateText,
        String principalText,
        String capacity,
        String valueDate,
        String statusLabel) {}
