package com.acme.finance.spendctl.spendlimit.allocation;

/** How screens and exports show a spend limit allocation. */
public record SpendLimitAllocationView(
        String code,
        String nameText,
        String pinned,
        String retries,
        String limit,
        String priority,
        String statusLabel) {}
