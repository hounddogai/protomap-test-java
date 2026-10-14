package com.acme.finance.cashmgmt.liquidity.budget;

/** How screens and exports show a liquidity budget. */
public record LiquidityBudgetView(
        String codeText,
        String title,
        String archivedText,
        String timezone,
        String source,
        String amount,
        String statusLabel) {}
