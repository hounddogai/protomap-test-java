package com.acme.finance.closeops.journal.journalpolicy;

/** How screens and exports show a journal manifest. */
public record JournalManifestView(
        String code,
        String name,
        String attempts,
        String activeText,
        String capacityText,
        String version,
        String statusLabel) {}
