package com.acme.finance.cashmgmt.liquidity.allocation;

/** How screens and exports show a liquidity reservation. */
public record LiquidityReservationView(
        String codeText,
        String titleText,
        String ownerIdText,
        String budget,
        String score,
        String archived,
        String externalRef,
        String durationMinutes,
        String cost,
        String statusLabel) {}
