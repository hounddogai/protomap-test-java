package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLiquidityMetricThresholdRangeRule(double min, double max) implements SeasonalLiquidityMetricRule {
    @Override
    public List<String> check(SeasonalLiquidityMetric item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
