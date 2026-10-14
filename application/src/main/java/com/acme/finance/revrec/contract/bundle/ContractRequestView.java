package com.acme.finance.revrec.contract.bundle;

/** How screens and exports show a contract request. */
public record ContractRequestView(
        String code,
        String label,
        String active,
        String ownerId,
        String segment,
        String endsAt,
        String reviewer,
        String ratioText,
        String statusLabel) {}
