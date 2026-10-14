package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record LiquidityLedgerBudgetRangeRule(double min, double max) implements LiquidityLedgerRule {
    @Override
    public List<String> check(LiquidityLedger item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
