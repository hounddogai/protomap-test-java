package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.Map;

public record NameDefaultLiquidityMilestoneAdjuster(
        Map<String, Double> factors) implements DefaultLiquidityMilestoneFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DefaultLiquidityMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
