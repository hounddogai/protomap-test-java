package com.acme.finance.taxops.withholding.rule;

/** How screens and exports show a withholding rule. */
public record WithholdingRuleView(
        String codeText,
        String title,
        String bookingDateText,
        String interestRateText,
        String unit,
        String weight,
        String active,
        String approvalLimit,
        String pinned,
        String fiscalPeriod,
        String attempts,
        String statusLabel) {}
