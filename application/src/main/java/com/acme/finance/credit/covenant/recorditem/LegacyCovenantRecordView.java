package com.acme.finance.credit.covenant.recorditem;

/** How screens and exports show a legacy covenant record. */
public record LegacyCovenantRecordView(
        String codeText,
        String title,
        String budget,
        String score,
        String costCenter,
        String statusLabel) {}
