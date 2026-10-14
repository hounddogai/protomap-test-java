package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.Map;

public record TitleLiquidityProfileAdjuster(Map<String, Double> factors) implements LiquidityProfileStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LiquidityProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
