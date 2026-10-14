package com.acme.finance.cashmgmt.liquidity.estimate;

/** How screens and exports show a scheduled liquidity profile. */
public record ScheduledLiquidityProfileView(
        String code,
        String name,
        String activeText,
        String sequence,
        String invoiceRef,
        String checksum,
        String discount,
        String statusLabel) {}
