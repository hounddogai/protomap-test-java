package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.Map;

public record LabelLiquidityTierAdjuster(Map<String, Double> factors) implements LiquidityTierStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LiquidityTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
