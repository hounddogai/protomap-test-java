package com.acme.finance.credit.covenant.agreement;

/** How screens and exports show a fallback covenant record. */
public record FallbackCovenantRecordView(
        String codeText,
        String title,
        String cost,
        String ceiling,
        String graceDays,
        String weightText,
        String channel,
        String statusLabel) {}
