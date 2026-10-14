package com.acme.finance.taxops.nexus.target;

/** How screens and exports show a nexus target. */
public record NexusTargetView(
        String code,
        String titleText,
        String entityCode,
        String updatedAtText,
        String channelText,
        String createdAt,
        String counterparty,
        String retries,
        String statusLabel) {}
