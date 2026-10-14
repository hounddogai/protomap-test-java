package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.Map;

public record LocaleLiquidityMilestoneAdjuster(Map<String, Double> factors) implements LiquidityMilestoneFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(LiquidityMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
