package com.acme.finance.spendctl.spendlimit.window;

/** How screens and exports show a spend limit window. */
public record SpendLimitWindowView(
        String code,
        String label,
        String source,
        String archivedText,
        String valueDate,
        String active,
        String rate,
        String segment,
        String channel,
        String statusLabel) {}
