package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.Map;

public record LabelSeasonalLiquidityCheckpointAdjuster(
        Map<String, Double> factors) implements SeasonalLiquidityCheckpointStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SeasonalLiquidityCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
