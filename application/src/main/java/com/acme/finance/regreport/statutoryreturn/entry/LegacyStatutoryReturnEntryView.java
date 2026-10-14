package com.acme.finance.regreport.statutoryreturn.entry;

/** How screens and exports show a legacy statutory return entry. */
public record LegacyStatutoryReturnEntryView(
        String code,
        String title,
        String retries,
        String contactEmail,
        String interestRate,
        String timezone,
        String notes,
        String channelText,
        String statusLabel) {}
