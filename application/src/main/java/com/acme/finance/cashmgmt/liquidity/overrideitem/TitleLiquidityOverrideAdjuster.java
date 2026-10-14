package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.Map;

public record TitleLiquidityOverrideAdjuster(Map<String, Double> factors) implements LiquidityOverrideStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LiquidityOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
