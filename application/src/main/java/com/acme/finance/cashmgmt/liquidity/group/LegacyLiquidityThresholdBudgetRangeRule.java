package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LegacyLiquidityThresholdBudgetRangeRule(double min, double max) implements LegacyLiquidityThresholdRule {
    @Override
    public List<String> check(LegacyLiquidityThreshold item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
