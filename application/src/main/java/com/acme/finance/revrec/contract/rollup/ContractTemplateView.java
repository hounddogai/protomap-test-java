package com.acme.finance.revrec.contract.rollup;

/** How screens and exports show a contract template. */
public record ContractTemplateView(
        String code,
        String label,
        String interestRate,
        String reviewerText,
        String ledgerCode,
        String statusLabel) {}
