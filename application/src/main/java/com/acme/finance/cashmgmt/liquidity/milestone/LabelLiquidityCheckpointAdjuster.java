package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.Map;

public record LabelLiquidityCheckpointAdjuster(Map<String, Double> factors) implements LiquidityCheckpointFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LiquidityCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
