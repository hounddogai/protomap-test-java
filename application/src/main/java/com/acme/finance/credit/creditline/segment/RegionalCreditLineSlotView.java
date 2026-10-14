package com.acme.finance.credit.creditline.segment;

/** How screens and exports show a regional credit line slot. */
public record RegionalCreditLineSlotView(
        String codeText,
        String label,
        String principal,
        String priority,
        String contactEmail,
        String fiscalPeriodText,
        String valueDateText,
        String tenorDays,
        String expiresAt,
        String statusLabel) {}
