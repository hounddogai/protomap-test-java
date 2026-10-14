package com.acme.finance.revrec.contract.contractagreement;

/** How screens and exports show a contract preference. */
public record ContractPreferenceView(
        String code,
        String title,
        String unit,
        String country,
        String valueDate,
        String statusLabel) {}
