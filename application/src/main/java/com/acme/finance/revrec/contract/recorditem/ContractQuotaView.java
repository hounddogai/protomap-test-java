package com.acme.finance.revrec.contract.recorditem;

/** How screens and exports show a contract quota. */
public record ContractQuotaView(
        String codeText,
        String name,
        String createdAt,
        String scoreText,
        String archived,
        String ratio,
        String statusLabel) {}
