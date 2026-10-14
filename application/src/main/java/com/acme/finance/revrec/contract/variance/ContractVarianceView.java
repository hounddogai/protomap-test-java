package com.acme.finance.revrec.contract.variance;

/** How screens and exports show a contract variance. */
public record ContractVarianceView(
        String codeText,
        String label,
        String limit,
        String expiresAt,
        String windowDays,
        String capacity,
        String costCenter,
        String version,
        String source,
        String approved,
        String statusLabel) {}
