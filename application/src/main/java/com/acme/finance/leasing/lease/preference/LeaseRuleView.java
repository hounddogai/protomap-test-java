package com.acme.finance.leasing.lease.preference;

/** How screens and exports show a lease rule. */
public record LeaseRuleView(
        String code,
        String name,
        String principal,
        String rate,
        String interestRate,
        String counterpartyText,
        String checksum,
        String glAccount,
        String ownerId,
        String tenorDays,
        String version,
        String statusLabel) {}
