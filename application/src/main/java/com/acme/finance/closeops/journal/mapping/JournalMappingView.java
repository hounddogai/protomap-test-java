package com.acme.finance.closeops.journal.mapping;

/** How screens and exports show a journal mapping. */
public record JournalMappingView(
        String code,
        String title,
        String category,
        String limit,
        String interestRateText,
        String phone,
        String channelText,
        String graceDays,
        String ownerId,
        String name,
        String statusLabel) {}
