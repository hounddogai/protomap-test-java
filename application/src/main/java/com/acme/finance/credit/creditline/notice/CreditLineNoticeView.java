package com.acme.finance.credit.creditline.notice;

/** How screens and exports show a credit line notice. */
public record CreditLineNoticeView(
        String code,
        String titleText,
        String reviewerText,
        String rate,
        String description,
        String pinned,
        String tenorDays,
        String retries,
        String counterparty,
        String statusLabel) {}
