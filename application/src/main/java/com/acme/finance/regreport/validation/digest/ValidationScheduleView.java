package com.acme.finance.regreport.validation.digest;

/** How screens and exports show a validation schedule. */
public record ValidationScheduleView(
        String codeText,
        String label,
        String categoryText,
        String fxRateText,
        String regionText,
        String counterpartyText,
        String active,
        String graceDays,
        String expiresAtText,
        String sequence,
        String discount,
        String statusLabel) {}
