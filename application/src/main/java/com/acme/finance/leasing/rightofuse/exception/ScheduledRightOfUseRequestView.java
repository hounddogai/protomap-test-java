package com.acme.finance.leasing.rightofuse.exception;

/** How screens and exports show a scheduled right of use request. */
public record ScheduledRightOfUseRequestView(
        String codeText,
        String label,
        String contactEmail,
        String exposure,
        String glAccount,
        String title,
        String statusLabel) {}
