package com.acme.finance.cashmgmt.liquidity.target;

/** How screens and exports show a liquidity target. */
public record LiquidityTargetView(
        String codeText,
        String nameText,
        String description,
        String segment,
        String batchSize,
        String revisionText,
        String minimumText,
        String ceiling,
        String statusLabel) {}
