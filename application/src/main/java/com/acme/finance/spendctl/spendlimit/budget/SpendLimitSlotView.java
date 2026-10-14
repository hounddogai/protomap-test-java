package com.acme.finance.spendctl.spendlimit.budget;

/** How screens and exports show a spend limit slot. */
public record SpendLimitSlotView(
        String code,
        String label,
        String createdAt,
        String channel,
        String approved,
        String segment,
        String retries,
        String budgetText,
        String statusLabel) {}
