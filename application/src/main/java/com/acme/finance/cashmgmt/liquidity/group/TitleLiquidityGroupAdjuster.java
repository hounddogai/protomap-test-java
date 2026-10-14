package com.acme.finance.cashmgmt.liquidity.group;

import java.util.Map;

public record TitleLiquidityGroupAdjuster(Map<String, Double> factors) implements LiquidityGroupModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LiquidityGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
