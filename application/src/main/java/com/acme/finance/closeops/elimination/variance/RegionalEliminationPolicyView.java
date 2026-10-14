package com.acme.finance.closeops.elimination.variance;

/** How screens and exports show a regional elimination policy. */
public record RegionalEliminationPolicyView(
        String code,
        String name,
        String fiscalPeriodText,
        String createdAt,
        String discount,
        String graceDaysText,
        String glAccount,
        String phone,
        String costCenter,
        String statusLabel) {}
