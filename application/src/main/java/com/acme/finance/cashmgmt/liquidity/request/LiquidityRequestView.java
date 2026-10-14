package com.acme.finance.cashmgmt.liquidity.request;

/** How screens and exports show a liquidity request. */
public record LiquidityRequestView(
        String code,
        String labelText,
        String pinned,
        String exposureText,
        String quantityText,
        String ratio,
        String tenorDays,
        String batchSize,
        String reviewer,
        String unit,
        String statusLabel) {}
