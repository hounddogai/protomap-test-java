package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.Map;

public record UnitLiquidityExceptionAdjuster(Map<String, Double> factors) implements LiquidityExceptionFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LiquidityException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
