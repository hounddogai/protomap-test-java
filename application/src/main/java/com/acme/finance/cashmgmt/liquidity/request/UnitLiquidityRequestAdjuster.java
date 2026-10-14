package com.acme.finance.cashmgmt.liquidity.request;

import java.util.Map;

public record UnitLiquidityRequestAdjuster(Map<String, Double> factors) implements LiquidityRequestStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LiquidityRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
