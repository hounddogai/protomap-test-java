package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.ArrayList;
import java.util.List;

public record LiquidityVarianceGraceDaysRangeRule(int min, int max) implements LiquidityVarianceRule {
    @Override
    public List<String> check(LiquidityVariance item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
