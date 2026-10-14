package com.acme.finance.taxops.nexus.metric;

/** How screens and exports show a pending nexus quota. */
public record PendingNexusQuotaView(
        String code,
        String nameText,
        String approvalLimit,
        String createdAt,
        String pinned,
        String versionText,
        String interestRate,
        String valueDate,
        String ownerId,
        String amount,
        String statusLabel) {}
