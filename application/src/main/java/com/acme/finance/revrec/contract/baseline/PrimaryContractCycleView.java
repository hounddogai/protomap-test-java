package com.acme.finance.revrec.contract.baseline;

/** How screens and exports show a primary contract cycle. */
public record PrimaryContractCycleView(
        String code,
        String title,
        String name,
        String costText,
        String currencyText,
        String phoneText,
        String counterparty,
        String archivedText,
        String endsAtText,
        String statusLabel) {}
