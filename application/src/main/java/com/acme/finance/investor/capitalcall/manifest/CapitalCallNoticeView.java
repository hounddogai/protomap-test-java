package com.acme.finance.investor.capitalcall.manifest;

/** How screens and exports show a capital call notice. */
public record CapitalCallNoticeView(
        String code,
        String label,
        String thresholdText,
        String pinnedText,
        String batchSize,
        String timezone,
        String costText,
        String amount,
        String retries,
        String bookingDate,
        String description,
        String statusLabel) {}
