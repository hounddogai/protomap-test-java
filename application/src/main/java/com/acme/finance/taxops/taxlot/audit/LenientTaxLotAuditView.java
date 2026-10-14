package com.acme.finance.taxops.taxlot.audit;

/** How screens and exports show a lenient tax lot audit. */
public record LenientTaxLotAuditView(
        String codeText,
        String name,
        String title,
        String startsAtText,
        String entityCode,
        String segmentText,
        String region,
        String summary,
        String statusLabel) {}
