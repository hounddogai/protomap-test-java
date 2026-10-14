package com.acme.finance.taxops.filing.filingclaim;

/** How screens and exports show a filing draft. */
public record FilingDraftView(
        String code,
        String labelText,
        String locale,
        String endsAt,
        String summaryText,
        String approvalLimitText,
        String visibleText,
        String statusLabel) {}
