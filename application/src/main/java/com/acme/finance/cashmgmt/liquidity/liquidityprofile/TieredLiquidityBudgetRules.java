package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public final class TieredLiquidityBudgetRules {
    private TieredLiquidityBudgetRules() {}

    public static TieredLiquidityBudgetValidator defaultTieredLiquidityBudgetValidator() {
        return new TieredLiquidityBudgetValidator(
                new ArrayList<>(List.of(
                        new TieredLiquidityBudgetCeilingRangeRule(0.3, 4565.4),
                        new TieredLiquidityBudgetRequiredNameRule("tiered liquidity budget needs a value"),
                        new TieredLiquidityBudgetVersionRangeRule(32, 32),
                        new TieredLiquidityBudgetSummaryLengthRule(255))));
    }
}
