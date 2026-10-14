package com.acme.finance.leasing.amortization.audit;

/** How screens and exports show a legacy amortization adjustment. */
public record LegacyAmortizationAdjustmentView(
        String code,
        String label,
        String reviewer,
        String entityCodeText,
        String costText,
        String limit,
        String approvalLimit,
        String segment,
        String statusLabel) {}
