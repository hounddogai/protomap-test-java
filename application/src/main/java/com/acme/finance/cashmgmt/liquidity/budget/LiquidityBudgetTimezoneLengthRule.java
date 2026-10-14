package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public record LiquidityBudgetTimezoneLengthRule(int maxLength) implements LiquidityBudgetRule {
    @Override
    public List<String> check(LiquidityBudget item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
