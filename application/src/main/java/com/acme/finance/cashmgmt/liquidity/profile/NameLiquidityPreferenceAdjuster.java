package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.Map;

public record NameLiquidityPreferenceAdjuster(Map<String, Double> factors) implements LiquidityPreferenceModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LiquidityPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
