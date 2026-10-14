package com.acme.finance.cashmgmt.liquidity.tier;

/** How screens and exports show a pending liquidity agreement. */
public record PendingLiquidityAgreementView(
        String code,
        String title,
        String exposureText,
        String ratio,
        String channel,
        String capacity,
        String checksumText,
        String phoneText,
        String retries,
        String discount,
        String statusLabel) {}
