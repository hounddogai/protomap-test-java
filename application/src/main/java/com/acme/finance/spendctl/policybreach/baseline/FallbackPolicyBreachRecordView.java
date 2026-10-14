package com.acme.finance.spendctl.policybreach.baseline;

/** How screens and exports show a fallback policy breach record. */
public record FallbackPolicyBreachRecordView(
        String code,
        String titleText,
        String versionText,
        String sequence,
        String ledgerCode,
        String quantity,
        String durationMinutes,
        String unit,
        String statusLabel) {}
