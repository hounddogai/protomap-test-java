package com.acme.finance.taxops.provision.group;

/** How screens and exports show a provision entry. */
public record ProvisionEntryView(
        String codeText,
        String titleText,
        String pinned,
        String discount,
        String channel,
        String categoryText,
        String statusLabel) {}
