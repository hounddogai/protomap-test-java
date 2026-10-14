package com.acme.finance.cashmgmt.liquidity.digest;

/** How screens and exports show a liquidity digest. */
public record LiquidityDigestView(
        String code,
        String label,
        String checksum,
        String valueDateText,
        String endsAt,
        String region,
        String descriptionText,
        String floorValueText,
        String limit,
        String fiscalPeriod,
        String statusLabel) {}
