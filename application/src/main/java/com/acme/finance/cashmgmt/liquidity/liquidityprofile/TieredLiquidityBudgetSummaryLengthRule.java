package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.ArrayList;
import java.util.List;

public record TieredLiquidityBudgetSummaryLengthRule(int maxLength) implements TieredLiquidityBudgetRule {
    @Override
    public List<String> check(TieredLiquidityBudget item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
