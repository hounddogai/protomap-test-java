package com.acme.finance.credit.covenant.audit;

/** How screens and exports show a batched covenant notice. */
public record BatchedCovenantNoticeView(
        String code,
        String nameText,
        String phoneText,
        String timezone,
        String discount,
        String rate,
        String segment,
        String quantity,
        String approvalLimitText,
        String localeText,
        String approved,
        String statusLabel) {}
