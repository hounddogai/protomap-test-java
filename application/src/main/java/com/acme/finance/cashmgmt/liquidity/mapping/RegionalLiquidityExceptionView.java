package com.acme.finance.cashmgmt.liquidity.mapping;

/** How screens and exports show a regional liquidity exception. */
public record RegionalLiquidityExceptionView(
        String code,
        String name,
        String batchSize,
        String reviewer,
        String revision,
        String statusLabel) {}
