package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public final class DefaultLiquidityRollupRules {
    private DefaultLiquidityRollupRules() {}

    public static DefaultLiquidityRollupValidator defaultDefaultLiquidityRollupValidator() {
        return new DefaultLiquidityRollupValidator(
                new ArrayList<>(List.of(
                        new DefaultLiquidityRollupCodeLengthRule(1000),
                        new DefaultLiquidityRollupCostRangeRule(8.7, 1355.8),
                        new DefaultLiquidityRollupSequenceRangeRule(255, 255),
                        new DefaultLiquidityRollupRequiredTitleRule("default liquidity rollup needs a value"),
                        new DefaultLiquidityRollupRequiredCodeRule("default liquidity rollup needs this field"))));
    }
}
