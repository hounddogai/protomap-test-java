package com.acme.finance.spendctl.policybreach.ledger;

/** How screens and exports show a policy breach score. */
public record PolicyBreachScoreView(
        String codeText,
        String name,
        String windowDays,
        String margin,
        String durationMinutes,
        String counterpartyText,
        String fxRate,
        String entityCodeText,
        String countryText,
        String invoiceRef,
        String statusLabel) {}
