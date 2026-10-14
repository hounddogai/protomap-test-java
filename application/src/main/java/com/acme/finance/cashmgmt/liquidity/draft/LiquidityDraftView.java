package com.acme.finance.cashmgmt.liquidity.draft;

/** How screens and exports show a liquidity draft. */
public record LiquidityDraftView(
        String codeText,
        String nameText,
        String taxRate,
        String checksum,
        String score,
        String category,
        String statusLabel) {}
