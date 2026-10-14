package com.acme.finance.cashmgmt.liquidity.draft;

/** How screens and exports show a liquidity audit. */
public record LiquidityAuditView(
        String code,
        String label,
        String timezone,
        String entityCode,
        String valueDate,
        String phoneText,
        String windowDaysText,
        String counterparty,
        String costCenter,
        String quantity,
        String statusLabel) {}
