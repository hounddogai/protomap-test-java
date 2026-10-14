package com.acme.finance.regreport.validation.policy;

/** How screens and exports show a validation policy. */
public record ValidationPolicyView(
        String codeText,
        String label,
        String ledgerCode,
        String fiscalPeriod,
        String endsAt,
        String approvalLimit,
        String sequenceText,
        String country,
        String visible,
        String statusLabel) {}
