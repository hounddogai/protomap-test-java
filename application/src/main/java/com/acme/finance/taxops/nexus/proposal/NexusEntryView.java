package com.acme.finance.taxops.nexus.proposal;

/** How screens and exports show a nexus entry. */
public record NexusEntryView(
        String codeText,
        String label,
        String principalText,
        String threshold,
        String locale,
        String timezoneText,
        String marginText,
        String statusLabel) {}
