package com.acme.finance.cashmgmt.bankstatement.batch;

/** How screens and exports show a lenient bank statement template. */
public record LenientBankStatementTemplateView(
        String code,
        String titleText,
        String costCenterText,
        String category,
        String segment,
        String revision,
        String capacityText,
        String taxRateText,
        String statusLabel) {}
