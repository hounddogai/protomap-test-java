package com.acme.finance.regreport.statutoryreturn.notice;

/** How screens and exports show a statutory return notice. */
public record StatutoryReturnNoticeView(
        String code,
        String name,
        String interestRate,
        String expiresAt,
        String rateText,
        String limit,
        String approved,
        String revision,
        String ledgerCode,
        String statusLabel) {}
