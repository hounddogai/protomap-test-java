package com.acme.finance.cashmgmt.liquidity.mapping;

/** How screens and exports show a capped liquidity agreement. */
public record CappedLiquidityAgreementView(
        String code,
        String name,
        String reviewer,
        String maximumText,
        String budget,
        String attemptsText,
        String glAccount,
        String statusLabel) {}
