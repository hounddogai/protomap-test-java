package com.acme.finance.revrec.contract.allocation;

/** How screens and exports show a contract override. */
public record ContractOverrideView(
        String code,
        String name,
        String quantity,
        String exposure,
        String minimumText,
        String fxRateText,
        String statusLabel) {}
