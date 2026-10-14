package com.acme.finance.cashmgmt.pool.audit;

/** How screens and exports show a legacy pool entry. */
public record LegacyPoolEntryView(
        String codeText,
        String label,
        String descriptionText,
        String archived,
        String ledgerCode,
        String durationMinutes,
        String statusLabel) {}
