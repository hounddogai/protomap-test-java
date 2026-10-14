package com.acme.finance.taxops.provision.checkpoint;

/** How screens and exports show a provision tier. */
public record ProvisionTierView(
        String code,
        String title,
        String summaryText,
        String segment,
        String approvalLimit,
        String statusLabel) {}
