package com.acme.finance.cashmgmt.liquidity.request;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityRollupRules {
    private LiquidityRollupRules() {}

    public static LiquidityRollupValidator defaultLiquidityRollupValidator() {
        return new LiquidityRollupValidator(
                new ArrayList<>(List.of(
                        new LiquidityRollupRequiredCodeRule("liquidity rollup needs this field"),
                        new LiquidityRollupTagsLimitRule(255, new ArrayList<>()),
                        new LiquidityRollupNameLengthRule(16),
                        new LiquidityRollupLocaleLengthRule(120))));
    }
}
