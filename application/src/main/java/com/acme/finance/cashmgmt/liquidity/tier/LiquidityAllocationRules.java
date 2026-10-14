package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityAllocationRules {
    private LiquidityAllocationRules() {}

    public static LiquidityAllocationValidator defaultLiquidityAllocationValidator() {
        return new LiquidityAllocationValidator(
                new ArrayList<>(List.of(
                        new LiquidityAllocationExpiresAtRangeRule(120, 255),
                        new LiquidityAllocationRequiredCodeRule("liquidity allocation needs a value"),
                        new LiquidityAllocationCodePrefixRule("X"),
                        new LiquidityAllocationChannelLengthRule(255),
                        new LiquidityAllocationAllowedCodeRule(new ArrayList<>(List.of("tiered", "strict"))))));
    }
}
