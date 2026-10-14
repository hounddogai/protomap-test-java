package com.acme.finance.leasing.rightofuse.request;

/** How screens and exports show a pending right of use request. */
public record PendingRightOfUseRequestView(
        String codeText,
        String title,
        String summary,
        String pinned,
        String fiscalPeriod,
        String active,
        String endsAt,
        String statusLabel) {}
