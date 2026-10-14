package com.acme.finance.investor.distribution.claim;

/** How screens and exports show a distribution override. */
public record DistributionOverrideView(
        String codeText,
        String name,
        String channel,
        String budgetText,
        String timezone,
        String ownerId,
        String statusLabel) {}
