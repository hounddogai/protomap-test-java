package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.Map;

public record LabelLiquidityAdjustmentAdjuster(Map<String, Double> factors) implements LiquidityAdjustmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LiquidityAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
