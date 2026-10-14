package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.ArrayList;
import java.util.List;

public record LiquidityBudgetRequiredTitleRule(String message) implements LiquidityBudgetRule {
    @Override
    public List<String> check(LiquidityBudget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
