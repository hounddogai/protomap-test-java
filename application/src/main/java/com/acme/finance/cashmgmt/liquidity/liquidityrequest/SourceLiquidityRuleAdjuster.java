package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.Map;

public record SourceLiquidityRuleAdjuster(Map<String, Double> factors) implements LiquidityRuleModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LiquidityRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
