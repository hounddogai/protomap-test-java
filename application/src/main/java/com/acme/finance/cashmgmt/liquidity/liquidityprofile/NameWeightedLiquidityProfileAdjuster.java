package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.Map;

public record NameWeightedLiquidityProfileAdjuster(
        Map<String, Double> factors) implements WeightedLiquidityProfileStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WeightedLiquidityProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
