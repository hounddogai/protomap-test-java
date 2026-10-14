package com.acme.finance.cashmgmt.liquidity.request;

/** How screens and exports show a liquidity metric. */
public record LiquidityMetricView(
        String code,
        String nameText,
        String budget,
        String title,
        String summary,
        String unit,
        String durationMinutes,
        String invoiceRef,
        String tenorDays,
        String capacityText,
        String attempts,
        String statusLabel) {}
