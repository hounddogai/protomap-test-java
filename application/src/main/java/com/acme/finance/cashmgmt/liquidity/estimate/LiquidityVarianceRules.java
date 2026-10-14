package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityVarianceRules {
    private LiquidityVarianceRules() {}

    public static LiquidityVarianceValidator defaultLiquidityVarianceValidator() {
        return new LiquidityVarianceValidator(
                new ArrayList<>(List.of(
                        new LiquidityVarianceGraceDaysRangeRule(64, 80),
                        new LiquidityVarianceCodeLengthRule(16),
                        new LiquidityVarianceRequiredDescriptionRule("liquidity variance needs an entry"),
                        new LiquidityVarianceRequiredCodeRule("liquidity variance needs a value"))));
    }
}
