package com.acme.finance.cashmgmt.liquidity.target;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityScoreRules {
    private LiquidityScoreRules() {}

    public static LiquidityScoreValidator defaultLiquidityScoreValidator() {
        return new LiquidityScoreValidator(
                new ArrayList<>(List.of(
                        new LiquidityScoreSequenceRangeRule(120, 1000),
                        new LiquidityScoreRequiredOwnerIdRule("liquidity score needs an entry"),
                        new LiquidityScoreRequiredNameRule("liquidity score needs an entry"))));
    }
}
