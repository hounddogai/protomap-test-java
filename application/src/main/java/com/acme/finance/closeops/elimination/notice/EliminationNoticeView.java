package com.acme.finance.closeops.elimination.notice;

/** How screens and exports show a elimination notice. */
public record EliminationNoticeView(
        String code,
        String labelText,
        String principal,
        String amount,
        String marginText,
        String statusLabel) {}
