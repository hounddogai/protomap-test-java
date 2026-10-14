package com.acme.finance.revrec.contract.segment;

/** How screens and exports show a contract policy. */
public record ContractPolicyView(
        String code,
        String name,
        String source,
        String currencyText,
        String active,
        String ratio,
        String graceDays,
        String summary,
        String locale,
        String counterparty,
        String approvedText,
        String statusLabel) {}
