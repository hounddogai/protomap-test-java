package com.acme.finance.credit.limitbreach.snapshot;

/** How screens and exports show a limit breach slot. */
public record LimitBreachSlotView(
        String code,
        String name,
        String pinned,
        String exposureText,
        String visibleText,
        String limit,
        String rateText,
        String statusLabel) {}
