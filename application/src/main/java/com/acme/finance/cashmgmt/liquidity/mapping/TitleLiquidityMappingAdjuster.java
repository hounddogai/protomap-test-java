package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.Map;

public record TitleLiquidityMappingAdjuster(Map<String, Double> factors) implements LiquidityMappingAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LiquidityMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
