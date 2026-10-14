package com.acme.finance.credit.rating.cycle;

/** How screens and exports show a scheduled rating summary. */
public record ScheduledRatingSummaryView(
        String codeText,
        String name,
        String batchSize,
        String ratio,
        String glAccount,
        String counterparty,
        String minimum,
        String score,
        String categoryText,
        String locale,
        String statusLabel) {}
