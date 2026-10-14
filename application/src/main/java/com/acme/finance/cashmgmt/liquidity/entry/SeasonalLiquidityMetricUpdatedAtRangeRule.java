package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityMetricUpdatedAtRangeRule(int min, int max) implements SeasonalLiquidityMetricRule {
    @Override
    public List<String> check(SeasonalLiquidityMetric item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
