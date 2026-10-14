package com.acme.finance.leasing.amortization.amortizationrule;

/** How screens and exports show a regional amortization rule. */
public record RegionalAmortizationRuleView(
        String codeText,
        String label,
        String costCenterText,
        String expiresAt,
        String weight,
        String approvalLimitText,
        String retries,
        String timezone,
        String statusLabel) {}
