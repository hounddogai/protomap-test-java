package com.acme.finance.fpna.variance.notice;

/** How screens and exports show a primary variance notice. */
public record PrimaryVarianceNoticeView(
        String code,
        String title,
        String quantity,
        String source,
        String limit,
        String glAccount,
        String ledgerCode,
        String entityCode,
        String checksum,
        String statusLabel) {}
