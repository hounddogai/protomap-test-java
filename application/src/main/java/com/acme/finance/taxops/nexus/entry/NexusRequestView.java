package com.acme.finance.taxops.nexus.entry;

/** How screens and exports show a nexus request. */
public record NexusRequestView(
        String codeText,
        String title,
        String externalRefText,
        String notesText,
        String batchSizeText,
        String ceiling,
        String phoneText,
        String statusLabel) {}
