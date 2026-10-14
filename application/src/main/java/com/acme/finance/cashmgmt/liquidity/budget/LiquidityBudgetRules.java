package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityBudgetRules {
    private LiquidityBudgetRules() {}

    public static LiquidityBudgetValidator defaultLiquidityBudgetValidator() {
        return new LiquidityBudgetValidator(
                new ArrayList<>(List.of(
                        new LiquidityBudgetTitleLengthRule(255),
                        new LiquidityBudgetRequiredTitleRule("liquidity budget needs this field"),
                        new LiquidityBudgetTimezoneLengthRule(1000))));
    }
}
