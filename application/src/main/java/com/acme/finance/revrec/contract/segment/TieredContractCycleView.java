package com.acme.finance.revrec.contract.segment;

/** How screens and exports show a tiered contract cycle. */
public record TieredContractCycleView(
        String code,
        String labelText,
        String externalRefText,
        String description,
        String archived,
        String costCenter,
        String title,
        String amount,
        String statusLabel) {}
