package com.acme.finance.taxops.taxlot.plan;

/** How screens and exports show a tax lot notice. */
public record TaxLotNoticeView(
        String code,
        String nameText,
        String approvalLimitText,
        String channelText,
        String sourceText,
        String tenorDays,
        String windowDays,
        String sequence,
        String statusLabel) {}
