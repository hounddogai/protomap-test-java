package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.Map;

public record TitleTieredLiquidityScoreAdjuster(Map<String, Double> factors) implements TieredLiquidityScoreStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TieredLiquidityScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
