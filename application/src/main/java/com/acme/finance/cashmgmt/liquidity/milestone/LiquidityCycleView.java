package com.acme.finance.cashmgmt.liquidity.milestone;

/** How screens and exports show a liquidity cycle. */
public record LiquidityCycleView(
        String code,
        String labelText,
        String source,
        String createdAt,
        String graceDays,
        String unit,
        String floorValueText,
        String valueDate,
        String score,
        String statusLabel) {}
