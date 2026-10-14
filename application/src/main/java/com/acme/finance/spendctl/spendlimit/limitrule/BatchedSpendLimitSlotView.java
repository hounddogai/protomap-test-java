package com.acme.finance.spendctl.spendlimit.limitrule;

/** How screens and exports show a batched spend limit slot. */
public record BatchedSpendLimitSlotView(
        String code,
        String name,
        String fxRate,
        String capacity,
        String description,
        String visible,
        String ownerId,
        String statusLabel) {}
