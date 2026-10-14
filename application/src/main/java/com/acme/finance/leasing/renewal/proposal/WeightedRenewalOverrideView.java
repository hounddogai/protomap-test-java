package com.acme.finance.leasing.renewal.proposal;

/** How screens and exports show a weighted renewal override. */
public record WeightedRenewalOverrideView(
        String codeText,
        String name,
        String glAccount,
        String interestRateText,
        String ownerIdText,
        String reviewer,
        String statusLabel) {}
