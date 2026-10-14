package com.acme.finance.leasing.renewal.forecast;

/** How screens and exports show a renewal policy. */
public record RenewalPolicyView(
        String code,
        String name,
        String margin,
        String budgetText,
        String version,
        String durationMinutes,
        String approvalLimit,
        String sourceText,
        String ledgerCode,
        String interestRate,
        String checksum,
        String statusLabel) {}
