package com.acme.finance.regreport.filing.metric;

/** How screens and exports show a scheduled filing ledger. */
public record ScheduledFilingLedgerView(
        String codeText,
        String title,
        String region,
        String priority,
        String limitText,
        String ownerId,
        String pinned,
        String discount,
        String taxRateText,
        String statusLabel) {}
