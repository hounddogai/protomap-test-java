package com.acme.finance.leasing.rightofuse.exception;

/** How screens and exports show a right of use summary. */
public record RightOfUseSummaryView(
        String code,
        String nameText,
        String ratio,
        String country,
        String pinned,
        String label,
        String statusLabel) {}
