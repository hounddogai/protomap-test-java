package com.acme.finance.cashmgmt.liquidity.tier;

/** How screens and exports show a liquidity tier. */
public record LiquidityTierView(
        String codeText,
        String label,
        String entityCodeText,
        String durationMinutes,
        String description,
        String summary,
        String ownerId,
        String statusLabel) {}
