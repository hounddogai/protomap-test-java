package com.acme.finance.investor.commitment.allocation;

/** How screens and exports show a commitment group. */
public record CommitmentGroupView(
        String code,
        String nameText,
        String archivedText,
        String startsAtText,
        String windowDays,
        String taxRate,
        String segment,
        String active,
        String statusLabel) {}
