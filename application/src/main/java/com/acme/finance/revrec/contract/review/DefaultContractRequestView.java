package com.acme.finance.revrec.contract.review;

/** How screens and exports show a default contract request. */
public record DefaultContractRequestView(
        String code,
        String label,
        String maximum,
        String region,
        String glAccount,
        String statusLabel) {}
