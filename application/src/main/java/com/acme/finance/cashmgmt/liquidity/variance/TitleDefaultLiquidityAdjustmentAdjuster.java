package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.Map;

public record TitleDefaultLiquidityAdjustmentAdjuster(
        Map<String, Double> factors) implements DefaultLiquidityAdjustmentModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DefaultLiquidityAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
