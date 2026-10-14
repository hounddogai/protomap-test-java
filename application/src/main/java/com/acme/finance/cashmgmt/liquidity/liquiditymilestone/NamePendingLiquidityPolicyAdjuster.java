package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.Map;

public record NamePendingLiquidityPolicyAdjuster(Map<String, Double> factors) implements PendingLiquidityPolicyStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingLiquidityPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
