package com.acme.finance.taxops.withholding.proposal;

/** How screens and exports show a withholding notice. */
public record WithholdingNoticeView(
        String code,
        String titleText,
        String summaryText,
        String retries,
        String entityCode,
        String reviewer,
        String statusLabel) {}
