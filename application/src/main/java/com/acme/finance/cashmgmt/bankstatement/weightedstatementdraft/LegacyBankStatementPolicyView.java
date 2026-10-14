package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** How screens and exports show a legacy bank statement policy. */
public record LegacyBankStatementPolicyView(
        String code,
        String labelText,
        String segment,
        String maximum,
        String costCenter,
        String weight,
        String summary,
        String batchSizeText,
        String durationMinutes,
        String statusLabel) {}
