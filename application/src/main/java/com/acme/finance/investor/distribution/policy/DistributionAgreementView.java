package com.acme.finance.investor.distribution.policy;

/** How screens and exports show a distribution agreement. */
public record DistributionAgreementView(
        String code,
        String label,
        String entityCodeText,
        String reviewer,
        String archivedText,
        String limit,
        String summary,
        String statusLabel) {}
