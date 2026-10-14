package com.acme.finance.taxops.nexus.baseline;

/** How screens and exports show a nexus baseline. */
public record NexusBaselineView(
        String code,
        String titleText,
        String contactEmail,
        String channel,
        String labelText,
        String segment,
        String priorityText,
        String reviewer,
        String revision,
        String maximumText,
        String discount,
        String statusLabel) {}
