package com.acme.finance.fpna.driver.snapshot;

/** How screens and exports show a pending driver manifest. */
public record PendingDriverManifestView(
        String codeText,
        String name,
        String createdAt,
        String ownerIdText,
        String source,
        String glAccount,
        String segment,
        String threshold,
        String minimum,
        String descriptionText,
        String graceDaysText,
        String statusLabel) {}
