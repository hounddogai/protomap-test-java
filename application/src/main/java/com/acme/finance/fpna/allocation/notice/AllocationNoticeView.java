package com.acme.finance.fpna.allocation.notice;

/** How screens and exports show a allocation notice. */
public record AllocationNoticeView(
        String code,
        String title,
        String scoreText,
        String counterparty,
        String segment,
        String retries,
        String statusLabel) {}
