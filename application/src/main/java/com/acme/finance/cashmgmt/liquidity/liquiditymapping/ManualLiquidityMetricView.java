package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** How screens and exports show a manual liquidity metric. */
public record ManualLiquidityMetricView(
        String code,
        String name,
        String retriesText,
        String batchSize,
        String costCenter,
        String contactEmailText,
        String locale,
        String amountText,
        String country,
        String statusLabel) {}
