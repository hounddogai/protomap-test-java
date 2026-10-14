package com.acme.finance.cashmgmt.liquidity.mapping;

/** How screens and exports show a liquidity mapping. */
public record LiquidityMappingView(
        String codeText,
        String title,
        String costCenterText,
        String principalText,
        String externalRef,
        String notesText,
        String ratio,
        String statusLabel) {}
