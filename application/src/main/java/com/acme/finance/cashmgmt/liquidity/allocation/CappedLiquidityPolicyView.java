package com.acme.finance.cashmgmt.liquidity.allocation;

/** How screens and exports show a capped liquidity policy. */
public record CappedLiquidityPolicyView(
        String code,
        String label,
        String locale,
        String budget,
        String ledgerCodeText,
        String attemptsText,
        String durationMinutes,
        String capacityText,
        String statusLabel) {}
