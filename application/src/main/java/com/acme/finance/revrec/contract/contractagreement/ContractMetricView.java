package com.acme.finance.revrec.contract.contractagreement;

/** How screens and exports show a contract metric. */
public record ContractMetricView(
        String codeText,
        String label,
        String entityCode,
        String counterpartyText,
        String valueDate,
        String channel,
        String threshold,
        String glAccount,
        String description,
        String statusLabel) {}
