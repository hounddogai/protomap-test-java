package com.acme.finance.leasing.lease.entry;

/** How screens and exports show a lease entry. */
public record LeaseEntryView(
        String codeText,
        String titleText,
        String limit,
        String glAccountText,
        String name,
        String active,
        String batchSize,
        String entityCode,
        String archivedText,
        String startsAt,
        String ratio,
        String statusLabel) {}
