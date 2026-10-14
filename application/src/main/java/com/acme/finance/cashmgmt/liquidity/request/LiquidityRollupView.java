package com.acme.finance.cashmgmt.liquidity.request;

/** How screens and exports show a liquidity rollup. */
public record LiquidityRollupView(
        String codeText,
        String nameText,
        String priority,
        String localeText,
        String statusLabel) {}
